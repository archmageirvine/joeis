package irvine.oeis.a306;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.util.Pair;

/**
 * The word obtained by repeatedly appending its run lengths, starting with 1.
 * @author Gregory Morse
 */
public final class RunAppendWord {

  private static final class Node {
    private final Node mLeft;
    private final Node mRight;
    private final int mHeight;
    private final Z mLength;
    private final Z mFirst;
    private final Z mLast;
    private final Z mMax;
    private Runs mRuns;

    private Node(final Z symbol) {
      mLeft = null;
      mRight = null;
      mHeight = 1;
      mLength = Z.ONE;
      mFirst = symbol;
      mLast = symbol;
      mMax = symbol;
    }

    private Node(final Node left, final Node right) {
      mLeft = left;
      mRight = right;
      mHeight = 1 + Math.max(left.mHeight, right.mHeight);
      mLength = left.mLength.add(right.mLength);
      mFirst = left.mFirst;
      mLast = right.mLast;
      mMax = left.mMax.max(right.mMax);
    }
  }

  private static final class Runs {
    private final Z mLead;
    private final Node mMiddle;
    private final Z mTail;

    private Runs(final Z lead, final Node middle, final Z tail) {
      mLead = lead;
      mMiddle = middle;
      mTail = tail;
    }
  }

  private final Map<Z, Node> mLeaves = new HashMap<>();
  private final Map<Pair<Node, Node>, Node> mNodes = new HashMap<>();
  private final Map<Z, Map<Node, Z>> mCounts = new HashMap<>();
  private Node mAppended = leaf(Z.ONE);
  private Node mWord = mAppended;

  private Node leaf(final Z value) {
    return mLeaves.computeIfAbsent(value, Node::new);
  }

  private Node node(final Node left, final Node right) {
    return mNodes.computeIfAbsent(new Pair<>(left, right), key -> new Node(key.left(), key.right()));
  }

  private Node balance(final Node left, final Node right) {
    if (left.mHeight > right.mHeight + 1) {
      final Node l = left.mLeft;
      final Node r = left.mRight;
      if (l.mHeight >= r.mHeight) {
        return node(l, node(r, right));
      }
      return node(node(l, r.mLeft), node(r.mRight, right));
    }
    if (right.mHeight > left.mHeight + 1) {
      final Node l = right.mLeft;
      final Node r = right.mRight;
      if (r.mHeight >= l.mHeight) {
        return node(node(left, l), r);
      }
      return node(node(left, l.mLeft), node(l.mRight, r));
    }
    return node(left, right);
  }

  private Node join(final Node left, final Node right) {
    if (left == null) {
      return right;
    }
    if (right == null) {
      return left;
    }
    if (left.mHeight > right.mHeight + 1) {
      return balance(left.mLeft, join(left.mRight, right));
    }
    if (right.mHeight > left.mHeight + 1) {
      return balance(join(left, right.mLeft), right.mRight);
    }
    return node(left, right);
  }

  private Runs describe(final Node n) {
    if (n.mRuns == null) {
      if (n.mLeft == null) {
        n.mRuns = new Runs(Z.ONE, null, Z.ZERO);
      } else {
        final Runs l = describe(n.mLeft);
        final Runs r = describe(n.mRight);
        // Edge runs are the only runs whose lengths can change at this join.
        // The middle contains complete run lengths; a zero tail means one run.
        final boolean merge = n.mLeft.mLast.equals(n.mRight.mFirst);
        if (l.mTail.isZero()) {
          if (r.mTail.isZero()) {
            n.mRuns = merge ? new Runs(l.mLead.add(r.mLead), null, Z.ZERO) : new Runs(l.mLead, null, r.mLead);
          } else {
            n.mRuns = merge ? new Runs(l.mLead.add(r.mLead), r.mMiddle, r.mTail)
              : new Runs(l.mLead, join(leaf(r.mLead), r.mMiddle), r.mTail);
          }
        } else if (r.mTail.isZero()) {
          n.mRuns = merge ? new Runs(l.mLead, l.mMiddle, l.mTail.add(r.mLead))
            : new Runs(l.mLead, join(l.mMiddle, leaf(l.mTail)), r.mLead);
        } else {
          final Node bridge = merge ? leaf(l.mTail.add(r.mLead)) : node(leaf(l.mTail), leaf(r.mLead));
          n.mRuns = new Runs(l.mLead, join(join(l.mMiddle, bridge), r.mMiddle), r.mTail);
        }
      }
    }
    return n.mRuns;
  }

  private Node runLengths() {
    final Runs r = describe(mWord);
    return join(join(leaf(r.mLead), r.mMiddle), r.mTail.isZero() ? null : leaf(r.mTail));
  }

  /** Append the run lengths to the current generation. */
  public void advance() {
    mAppended = runLengths();
    mWord = join(mWord, mAppended);
  }

  /**
   * Length of the current word or the appended suffix.
   * @param suffix report the suffix only
   * @return length
   */
  public Z length(final boolean suffix) {
    return (suffix ? mAppended : mWord).mLength;
  }

  /**
   * Last entry of the current generation.
   * @return last entry
   */
  public Z last() {
    return mWord.mLast;
  }

  /**
   * Largest entry of the current word or its run-length transform.
   * @param runs report the maximum run length instead
   * @return largest entry
   */
  public Z maximum(final boolean runs) {
    return (runs ? runLengths() : mWord).mMax;
  }

  private Z count(final Node node, final Z symbol, final Map<Node, Z> cache) {
    if (symbol.compareTo(node.mMax) > 0) {
      return Z.ZERO;
    }
    if (node.mLeft == null) {
      return node.mFirst.equals(symbol) ? Z.ONE : Z.ZERO;
    }
    final Z hit = cache.get(node);
    if (hit != null) {
      return hit;
    }
    final Z total = count(node.mLeft, symbol, cache).add(count(node.mRight, symbol, cache));
    cache.put(node, total);
    return total;
  }

  private Map<Node, Z> counts(final Z symbol) {
    return mCounts.computeIfAbsent(symbol, key -> new IdentityHashMap<>());
  }

  /**
   * Number of occurrences of a symbol in the current generation.
   * @param symbol symbol to count
   * @param runs count occurrences in the run lengths instead
   * @return occurrence count
   */
  public Z occurrences(final Z symbol, final boolean runs) {
    return count(runs ? runLengths() : mWord, symbol, counts(symbol));
  }

  /**
   * Position of the specified occurrence of a symbol in the infinite word.
   * @param symbol symbol to find
   * @param ordinal one-based occurrence number
   * @return one-based position
   */
  public Z position(final Z symbol, final Z ordinal) {
    final Map<Node, Z> cache = counts(symbol);
    while (count(mWord, symbol, cache).compareTo(ordinal) < 0) {
      advance();
    }
    Node n = mWord;
    Z rank = ordinal;
    Z skipped = Z.ZERO;
    while (n.mLeft != null) {
      final Z c = count(n.mLeft, symbol, cache);
      if (c.compareTo(rank) >= 0) {
        n = n.mLeft;
      } else {
        rank = rank.subtract(c);
        skipped = skipped.add(n.mLeft.mLength);
        n = n.mRight;
      }
    }
    return skipped.add(1);
  }

  /**
   * Entry of the infinite word at a specified position.
   * @param position one-based position
   * @return entry at that position
   */
  public Z entry(final Z position) {
    while (mWord.mLength.compareTo(position) < 0) {
      advance();
    }
    Node n = mWord;
    Z k = position;
    while (n.mLeft != null) {
      if (n.mLeft.mLength.compareTo(k) >= 0) {
        n = n.mLeft;
      } else {
        k = k.subtract(n.mLeft.mLength);
        n = n.mRight;
      }
    }
    return n.mFirst;
  }

  private void append(final Node n, final StringBuilder sb) {
    if (n.mLeft == null) {
      sb.append(n.mFirst);
    } else {
      append(n.mLeft, sb);
      append(n.mRight, sb);
    }
  }

  /**
   * Concatenation of the decimal representations of all current entries.
   * @param suffix concatenate only the appended entries if true
   * @return encoded word
   */
  public Z concatenate(final boolean suffix) {
    final StringBuilder sb = new StringBuilder();
    append(suffix ? mAppended : mWord, sb);
    return new Z(sb.toString());
  }
}
