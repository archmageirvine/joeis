package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;

import irvine.math.z.Z;

/**
 * Counts binary rectangles whose 3 X 3 perimeters belong to prescribed cyclic words.
 * @author Gregory Morse
 */
public final class PerimeterPatternGrid {

  private static final int[] PERIMETER = {0, 1, 2, 5, 8, 7, 6, 3};
  private static final int GRAPH_LIMIT = 1 << 20;
  private static final int CACHE_LIMIT = 1 << 21;
  private static final int STREAM_CACHE = 1 << 18;
  private final int[] mRules;
  private final int[] mBelow;
  private final boolean mReflect;
  private final Map<Integer, List<Z>> mCounts = new HashMap<>();
  private final Map<Integer, Transfer> mTransfers = new LinkedHashMap<>(16, 0.75f, true);
  private final Map<Integer, Streaming> mStreams = new LinkedHashMap<>(16, 0.75f, true);
  private int mCached = 0;
  private int mStreamCached = 0;

  /**
   * Set the allowed clockwise words (rotations by any number of positions).
   * @param words eight-bit perimeter words
   */
  public PerimeterPatternGrid(final String... words) {
    mRules = rules(words);
    mBelow = below(mRules);
    final String[] reflected = new String[words.length];
    for (int k = 0; k < words.length; ++k) {
      reflected[k] = new StringBuilder(words[k]).reverse().toString();
    }
    mReflect = Arrays.equals(mRules, rules(reflected));
  }

  static int[] rules(final String... words) {
    final int[] next = new int[64];
    for (final String word : words) {
      if (word.length() != PERIMETER.length) {
        throw new IllegalArgumentException(word);
      }
      for (int shift = 0; shift < PERIMETER.length; ++shift) {
        int tile = 0;
        for (int i = 0; i < PERIMETER.length; ++i) {
          final char bit = word.charAt((shift + i) & 7);
          if (bit != '0' && bit != '1') {
            throw new IllegalArgumentException(word);
          }
          tile |= (bit - '0') << PERIMETER[i];
        }
        for (int center = 0; center <= 1; ++center) {
          final int a = column(tile, 0);
          final int b = column(tile | (center << 4), 1);
          final int c = column(tile, 2);
          next[(a << 3) | b] |= 1 << c;
        }
      }
    }
    return next;
  }

  private static int column(final int tile, final int col) {
    return ((tile >>> col) & 1) | ((tile >>> (col + 2)) & 2) | ((tile >>> (col + 4)) & 4);
  }

  private static int[] below(final int[] rules) {
    final int[] next = new int[1024];
    for (int a = 0; a < 4; ++a) {
      for (int b = 0; b < 4; ++b) {
        for (int states = 1; states < 16; ++states) {
          for (int c = 0; c < 4; ++c) {
            int reachable = 0;
            for (int s = 0; s < 4; ++s) {
              if ((states & (1 << s)) != 0) {
                final int u = a + 4 * (s >>> 1);
                final int v = b + 4 * (s & 1);
                final int available = rules[(u << 3) | v];
                for (int bit = 0; bit < 2; ++bit) {
                  if ((available & (1 << (c + 4 * bit))) != 0) {
                    reachable |= 1 << (2 * (s & 1) + bit);
                  }
                }
              }
            }
            next[belowIndex(a, b, states, c)] = reachable;
          }
        }
      }
    }
    return next;
  }

  private static int belowIndex(final int a, final int b, final int states, final int c) {
    return (a << 8) | (b << 6) | (states << 2) | c;
  }

  private Z stripCount(final int width) {
    Z[] layer = new Z[64];
    Arrays.fill(layer, Z.ONE);
    for (int at = 2; at < width; ++at) {
      final Z[] next = new Z[64];
      Arrays.fill(next, Z.ZERO);
      for (int state = 0; state < layer.length; ++state) {
        if (!layer[state].isZero()) {
          for (int mask = mRules[state]; mask != 0; mask &= mask - 1) {
            final int dest = ((state & 7) << 3) | Integer.numberOfTrailingZeros(mask);
            next[dest] = next[dest].add(layer[state]);
          }
        }
      }
      layer = next;
    }
    Z total = Z.ZERO;
    for (final Z value : layer) {
      total = total.add(value);
    }
    return total;
  }

  private static void visit(final int[] rules, final int at, final int state,
                            final char[] upper, final char[] lower, final BiConsumer<Object, Object> edge) {
    if (at == upper.length) {
      edge.accept(new String(upper), new String(lower));
      return;
    }
    for (int mask = rules[state]; mask != 0; mask &= mask - 1) {
      final int c = Integer.numberOfTrailingZeros(mask);
      upper[at] = (char) (c & 3);
      lower[at] = (char) (c >>> 1);
      visit(rules, at + 1, ((state & 7) << 3) | c, upper, lower, edge);
    }
  }

  private static void visitPacked(final int width, final int[] rules, final int at, final int state,
                                  final long upper, final long lower, final BiConsumer<Object, Object> edge) {
    if (at == width) {
      edge.accept(upper, lower);
      return;
    }
    for (int mask = rules[state]; mask != 0; mask &= mask - 1) {
      final int c = Integer.numberOfTrailingZeros(mask);
      visitPacked(width, rules, at + 1, ((state & 7) << 3) | c,
        (upper << 2) | (c & 3), (lower << 2) | (c >>> 1), edge);
    }
  }

  private static void strips(final int width, final int[] rules, final BiConsumer<Object, Object> edge) {
    final boolean packed = width <= 32;
    final char[] upper = packed ? null : new char[width];
    final char[] lower = packed ? null : new char[width];
    for (int state = 0; state < rules.length; ++state) {
      if (rules[state] != 0) {
        final int a = state >>> 3;
        final int b = state & 7;
        if (packed) {
          visitPacked(width, rules, 2, state, ((a & 3) << 2) | (b & 3), ((a >>> 1) << 2) | (b >>> 1), edge);
        } else {
          upper[0] = (char) (a & 3);
          upper[1] = (char) (b & 3);
          lower[0] = (char) (a >>> 1);
          lower[1] = (char) (b >>> 1);
          visit(rules, 2, state, upper, lower, edge);
        }
      }
    }
  }

  // Used only to choose the representation; it does not truncate counts.
  private static int edges(final int width, final int[] rules) {
    int[] count = new int[rules.length];
    Arrays.fill(count, 1);
    for (int col = 2; col < width; ++col) {
      final int[] next = new int[rules.length];
      for (int state = 0; state < count.length; ++state) {
        for (int mask = rules[state]; mask != 0; mask &= mask - 1) {
          final int end = ((state & 7) << 3) | Integer.numberOfTrailingZeros(mask);
          next[end] = Math.min(GRAPH_LIMIT + 1, next[end] + count[state]);
        }
      }
      count = next;
    }
    int sum = 0;
    for (final int n : count) {
      sum = Math.min(GRAPH_LIMIT + 1, sum + n);
    }
    return sum;
  }

  private static final class Transfer {
    private final long[] mEdges;
    private final int mSize;
    private long[] mSmall;
    private Z[] mPrevious;
    private int mHeight = 2;

    private Transfer(final int width, final int[] rules, final int size) {
      mEdges = new long[size];
      final Map<Object, Integer> ids = new HashMap<>();
      final int[] at = {0};
      strips(width, rules, (upper, lower) -> {
        final int source = ids.computeIfAbsent(upper, key -> ids.size());
        final int dest = ids.computeIfAbsent(lower, key -> ids.size());
        mEdges[at[0]++] = ((long) source << 32) | dest;
      });
      mSize = ids.size();
      mSmall = new long[mSize];
      Arrays.fill(mSmall, 1);
    }

    private int weight() {
      return mEdges.length + 4 * mSize;
    }

    private boolean advanceSmall() {
      final long[] next = new long[mSize];
      for (final long edge : mEdges) {
        final long value = mSmall[(int) (edge >>> 32)];
        final int dest = (int) edge;
        if (Long.MAX_VALUE - next[dest] < value) {
          mPrevious = new Z[mSize];
          for (int k = 0; k < mSize; ++k) {
            if (mSmall[k] != 0) {
              mPrevious[k] = Z.valueOf(mSmall[k]);
            }
          }
          mSmall = null;
          // Recompute the step from the exact previous row in arbitrary precision.
          return false;
        }
        next[dest] += value;
      }
      mSmall = next;
      return true;
    }

    private void advance() {
      if (mSmall != null && advanceSmall()) {
        return;
      }
      final Z[] next = new Z[mSize];
      for (final long edge : mEdges) {
        final Z count = mPrevious[(int) (edge >>> 32)];
        if (count != null) {
          final int dest = (int) edge;
          next[dest] = next[dest] == null ? count : next[dest].add(count);
        }
      }
      mPrevious = next;
    }

    private Z total() {
      Z total = Z.ZERO;
      if (mSmall != null) {
        long sum = 0;
        for (final long value : mSmall) {
          if (Long.MAX_VALUE - sum < value) {
            total = total.add(sum);
            sum = 0;
          }
          sum += value;
        }
        return total.add(sum);
      }
      for (final Z value : mPrevious) {
        if (value != null) {
          total = total.add(value);
        }
      }
      return total;
    }

    private void extend(final int height, final List<Z> counts) {
      while (mHeight < height) {
        advance();
        if (++mHeight - 3 == counts.size()) {
          counts.add(total());
        }
      }
    }
  }

  private static void scan(final int width, final int height, final int[] rules, final List<Z> counts) {
    Map<Object, Z> previous = null;
    for (int row = 3; row <= height; ++row) {
      final Map<Object, Z> from = previous;
      final Map<Object, Z> to = new HashMap<>();
      strips(width, rules, (upper, lower) -> {
        final Z count = from == null ? Z.ONE : from.get(upper);
        if (count != null) {
          to.merge(lower, count, Z::add);
        }
      });
      previous = to;
      if (row - 3 == counts.size()) {
        Z sum = Z.ZERO;
        for (final Z count : to.values()) {
          sum = sum.add(count);
        }
        counts.add(sum);
      }
    }
  }

  private void retain(final int width, final Transfer transfer) {
    final int weight = transfer.weight();
    if (weight <= CACHE_LIMIT) {
      while (mCached + weight > CACHE_LIMIT) {
        final int oldest = mTransfers.keySet().iterator().next();
        mCached -= mTransfers.remove(oldest).weight();
      }
      mTransfers.put(width, transfer);
      mCached += weight;
    }
  }

  private final class Streaming {
    private static final long EVEN = 0x5555555555555555L;
    private final int mWidth;
    private final long[] mSuffix;
    private final int[] mSeen;
    private int mGeneration = 0;
    private Map<Long, Z> mFrontier;
    private int mHeight = 2;

    private Streaming(final int width) {
      mWidth = width;
      mSuffix = new long[width * 64];
      mSeen = new int[mSuffix.length];
    }

    private long canonical(final long profile) {
      if (!mReflect) {
        return profile;
      }
      final long rev = Long.reverse(profile);
      final long reflected = (((rev & EVEN) << 1) | ((rev >>> 1) & EVEN)) >>> (64 - 2 * mWidth);
      return Long.compareUnsigned(profile, reflected) < 0 ? profile : reflected;
    }

    private void start(final int at, final int a, final int b, final long lower, final int below,
                       final long[][] buffers, final Map<Long, Z> out) {
      final long[] source = buffers[at];
      if (at == mWidth) {
        long total = 0;
        for (final long value : source) {
          total += value;
        }
        out.merge(canonical(lower), Z.valueOf(total), Z::add);
        return;
      }
      final long[] next = buffers[at + 1];
      for (int c = 0; c < 4; ++c) {
        final int compatible = mBelow[belowIndex(a, b, below, c)];
        if (compatible == 0) {
          continue;
        }
        Arrays.fill(next, 0);
        long total = 0;
        for (int s = 0; s < 4; ++s) {
          if (source[s] != 0) {
            final int u = (a << 1) | (s >>> 1);
            final int v = (b << 1) | (s & 1);
            final int allowed = mRules[(u << 3) | v] >>> (c << 1);
            final int shift = (s & 1) << 1;
            if ((allowed & 1) != 0) {
              next[shift] += source[s];
              total += source[s];
            }
            if ((allowed & 2) != 0) {
              next[shift + 1] += source[s];
              total += source[s];
            }
          }
        }
        if (total != 0) {
          start(at + 1, b, c, (lower << 2) | c, compatible, buffers, out);
        }
      }
    }

    private Map<Long, Z> initial() {
      // Sum over the top row while retaining only its last two bits.
      final Map<Long, Z> out = new HashMap<>();
      final long[][] buffers = new long[mWidth + 1][4];
      Arrays.fill(buffers[2], 1);
      for (int a = 0; a < 4; ++a) {
        for (int b = 0; b < 4; ++b) {
          start(2, a, b, (a << 2) | b, 15, buffers, out);
        }
      }
      return out;
    }

    private int digit(final long profile, final int at) {
      return (int) (profile >>> (2 * (mWidth - 1 - at))) & 3;
    }

    private long suffix(final long upper, final int at, final int state) {
      if (at == mWidth) {
        return 1;
      }
      final int key = (at << 6) | state;
      if (mSeen[key] == mGeneration) {
        return mSuffix[key];
      }
      final int c = digit(upper, at);
      final int allowed = mRules[state];
      long total = 0;
      for (int d = c; d < 8; d += 4) {
        if ((allowed & (1 << d)) != 0) {
          total += suffix(upper, at + 1, ((state & 7) << 3) | d);
        }
      }
      mSeen[key] = mGeneration;
      mSuffix[key] = total;
      return total;
    }

    private long append(final long upper, final int at, final int state, final long lower, final int below,
                        final Z value, final Map<Long, Z> out) {
      if (at == mWidth) {
        out.merge(canonical(lower), value, Z::add);
        return 1;
      }
      final int c = digit(upper, at);
      final int allowed = mRules[state];
      long total = 0;
      for (int d = c; d < 8; d += 4) {
        if ((allowed & (1 << d)) != 0) {
          final int ld = d >>> 1;
          final int compatible = mBelow[belowIndex(state >>> 4, (state & 7) >>> 1, below, ld)];
          final int end = ((state & 7) << 3) | d;
          total += compatible == 0 ? suffix(upper, at + 1, end)
            : append(upper, at + 1, end, (lower << 2) | ld, compatible, value, out);
        }
      }
      return total;
    }

    private long row(final long upper, final Z value, final Map<Long, Z> out) {
      if (++mGeneration == 0) {
        Arrays.fill(mSeen, 0);
        ++mGeneration;
      }
      final int first = digit(upper, 0);
      final int second = digit(upper, 1);
      long total = 0;
      for (int a = first; a < 8; a += 4) {
        for (int b = second; b < 8; b += 4) {
          total += append(upper, 2, (a << 3) | b, ((a >>> 1) << 2) | (b >>> 1), 15, value, out);
        }
      }
      return total;
    }

    private void extend(final int height, final List<Z> counts) {
      while (mHeight < height) {
        Z total;
        if (mFrontier == null) {
          // Dead ends still count as completed rectangles, but cannot seed the next row.
          total = stripCount(mWidth);
          mFrontier = initial();
        } else {
          final Map<Long, Z> next = new HashMap<>();
          total = Z.ZERO;
          // Each representative has the same orbit transition counts as its reflection.
          for (final Map.Entry<Long, Z> e : mFrontier.entrySet()) {
            total = total.add(e.getValue().multiply(row(e.getKey(), e.getValue(), next)));
          }
          mFrontier = next;
        }
        if (++mHeight - 3 == counts.size()) {
          counts.add(total);
        }
      }
    }
  }

  private void stream(final int width, final int height, final List<Z> counts) {
    Streaming transfer = mStreams.remove(width);
    if (transfer == null) {
      transfer = new Streaming(width);
    } else {
      mStreamCached -= transfer.mFrontier.size();
    }
    transfer.extend(height, counts);
    final int weight = transfer.mFrontier.size();
    if (weight <= STREAM_CACHE) {
      while (mStreamCached + weight > STREAM_CACHE || mStreams.size() >= 16) {
        final int oldest = mStreams.keySet().iterator().next();
        mStreamCached -= mStreams.remove(oldest).mFrontier.size();
      }
      mStreams.put(width, transfer);
      mStreamCached += weight;
    }
  }

  Z streamingCount(final int rows, final int columns) {
    final List<Z> counts = new ArrayList<>();
    final int height = Math.max(rows, columns);
    new Streaming(Math.min(rows, columns)).extend(height, counts);
    return counts.get(height - 3);
  }

  /**
   * Count rectangles with the specified dimensions.
   * @param rows number of rows
   * @param columns number of columns
   * @return the number of rectangles
   */
  public Z count(final int rows, final int columns) {
    final int width = Math.min(rows, columns);
    if (width < 3) {
      return Z.ONE.shiftLeft((long) rows * columns);
    }
    final int height = Math.max(rows, columns);
    // A quarter-turn preserves the allowed cyclic words and swaps the dimensions.
    final List<Z> counts = mCounts.computeIfAbsent(width, k -> new ArrayList<>());
    if (counts.size() <= height - 3) {
      Transfer transfer = mTransfers.get(width);
      if (transfer == null) {
        final int size = edges(width, mRules);
        if (size > GRAPH_LIMIT) {
          if (width <= 32) {
            stream(width, height, counts);
          } else {
            scan(width, height, mRules, counts);
          }
          return counts.get(height - 3);
        }
        transfer = new Transfer(width, mRules, size);
        retain(width, transfer);
      }
      transfer.extend(height, counts);
    }
    return counts.get(height - 3);
  }

  /**
   * Count the square with side n+2.
   * @param n sequence index
   * @return the square count
   */
  public Z square(final long n) {
    final int side = Math.toIntExact(n + 2);
    return count(side, side);
  }

  /**
   * Count the rectangle of dimensions n+2 by k+2.
   * @param n row index
   * @param k column index
   * @return the rectangle count
   */
  public Z rectangle(final int n, final int k) {
    return count(Math.addExact(n, 2), Math.addExact(k, 2));
  }
}
