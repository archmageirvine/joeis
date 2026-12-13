package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Counts binary triangular grids in which each occupied vertex has a prescribed degree.
 * @author Gregory Morse
 */
public class TriangularGridDegree extends Sequence0 {

  /** Required symmetry, if any. */
  protected enum Symmetry {
    NONE, ROTATION, MIRROR, BOTH
  }

  private static final int[] DX = {1, 1, 0, -1, -1, 0};
  private static final int[] DY = {0, -1, -1, 0, 1, 1};
  private final int mDegree;
  private final Symmetry mSymmetry;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param degree required number of occupied neighbors
   * @param symmetry symmetry to impose
   */
  protected TriangularGridDegree(final int degree, final Symmetry symmetry) {
    mDegree = degree;
    mSymmetry = symmetry;
  }

  private int representative(final int n, final int x, final int y, final int z) {
    switch (mSymmetry) {
      case NONE:
        return x * n + y;
      case MIRROR:
        return Math.max(x, y) * n + Math.min(x, y);
      case ROTATION:
        return Math.max(x * n + y, Math.max(y * n + z, z * n + x));
      case BOTH:
      default:
        return Math.min(x, Math.min(y, z)) + n * Math.max(x, Math.max(y, z));
    }
  }

  private static class Factor {
    private final int mCenter;
    private final int[] mNeighbors;

    Factor(final int center, final int[] neighbors) {
      mCenter = center;
      mNeighbors = neighbors;
    }
  }

  private static class Check {
    private final Z mCenter;
    private final Z[] mMasks;
    private final long mCenterSmall;
    private final long[] mMasksSmall;
    private final int mMinimum;

    Check(final Factor factor, final int[] assigned, final int[] slots, final int time, final int degree, final boolean packed) {
      mMinimum = degree - (int) Arrays.stream(factor.mNeighbors).filter(v -> assigned[v] > time).count();
      final int[] weights = new int[slots.length];
      int max = 0;
      for (final int v : factor.mNeighbors) {
        if (assigned[v] <= time) {
          max = Math.max(max, ++weights[slots[v]]);
        }
      }
      mCenter = packed ? null : Z.ONE.shiftLeft(slots[factor.mCenter]);
      mCenterSmall = packed ? 1L << slots[factor.mCenter] : 0;
      mMasks = packed ? null : new Z[max];
      mMasksSmall = packed ? new long[max] : null;
      if (!packed) {
        Arrays.fill(mMasks, Z.ZERO);
      }
      for (int k = 0; k < weights.length; ++k) {
        if (weights[k] != 0) {
          if (packed) {
            mMasksSmall[weights[k] - 1] |= 1L << k;
          } else {
            mMasks[weights[k] - 1] = mMasks[weights[k] - 1].setBit(k);
          }
        }
      }
    }

    boolean valid(final long bits, final int degree) {
      if ((bits & mCenterSmall) == 0) {
        return true;
      }
      int sum = 0;
      for (int k = 0; k < mMasksSmall.length; ++k) {
        sum += (k + 1) * Long.bitCount(bits & mMasksSmall[k]);
      }
      return sum >= mMinimum && sum <= degree;
    }

    boolean valid(final Z bits, final int degree) {
      if (bits.and(mCenter).isZero()) {
        return true;
      }
      int sum = 0;
      for (int k = 0; k < mMasks.length; ++k) {
        sum += (k + 1) * bits.and(mMasks[k]).bitCount();
      }
      return sum >= mMinimum && sum <= degree;
    }
  }

  private static class Sweep {
    private final int[] mOrder;
    private final int[] mAssigned;
    private final int[] mLast;
    private final int[] mSlots;
    private int mWidth = 0;
    private long mScore = 0;

    Sweep(final Integer[] order, final Factor[] factors) {
      final int size = order.length;
      mOrder = Arrays.stream(order).mapToInt(Integer::intValue).toArray();
      mAssigned = new int[size];
      for (int k = 0; k < size; ++k) {
        mAssigned[order[k]] = k;
      }
      mLast = mAssigned.clone();
      for (final Factor factor : factors) {
        int end = mAssigned[factor.mCenter];
        for (final int v : factor.mNeighbors) {
          end = Math.max(end, mAssigned[v]);
        }
        mLast[factor.mCenter] = Math.max(mLast[factor.mCenter], end);
        for (final int v : factor.mNeighbors) {
          mLast[v] = Math.max(mLast[v], end);
        }
      }
      mSlots = new int[size];
      final int[] leased = new int[size];
      Arrays.fill(leased, -1);
      for (int k = 0; k < size; ++k) {
        int slot = 0;
        while (leased[slot] >= k) {
          ++slot;
        }
        mSlots[order[k]] = slot;
        leased[slot] = mLast[order[k]];
        mWidth = Math.max(mWidth, slot + 1);
        int live = 0;
        for (int j = 0; j < mWidth; ++j) {
          if (leased[j] >= k) {
            ++live;
          }
        }
        mScore += 1L << Math.min(live, 48);
      }
    }
  }

  private static class LiveProfile {
    private final long[] mConditional;
    private long mGuards = 0;
    private long mUnconditional = 0;

    LiveProfile(final Factor[] factors, final Sweep sweep, final int time) {
      mConditional = new long[sweep.mWidth];
      for (final Factor factor : factors) {
        final int center = sweep.mAssigned[factor.mCenter];
        long observed = center <= time ? 1L << sweep.mSlots[factor.mCenter] : 0;
        boolean pending = center > time;
        for (final int v : factor.mNeighbors) {
          if (sweep.mAssigned[v] <= time) {
            observed |= 1L << sweep.mSlots[v];
          } else {
            pending = true;
          }
        }
        if (pending) {
          if (center > time) {
            mUnconditional |= observed;
          } else {
            final int slot = sweep.mSlots[factor.mCenter];
            mGuards |= 1L << slot;
            mConditional[slot] |= observed;
          }
        }
      }
    }

    long reduce(final long key) {
      // An unfinished check with an already unoccupied center cannot read any bits.
      long live = mUnconditional;
      long guards = key & mGuards;
      while (guards != 0) {
        live |= mConditional[Long.numberOfTrailingZeros(guards)];
        guards &= guards - 1;
      }
      return key & live;
    }
  }

  private static Sweep chooseSweep(final List<Integer> reps, final Factor[] factors, final int n) {
    final Integer[] order = new Integer[reps.size()];
    for (int k = 0; k < order.length; ++k) {
      order[k] = k;
    }
    Sweep best = null;
    for (final boolean negate : new boolean[] {false, true}) {
      for (final int tilt : new int[] {0, 1, -1, 2, -2}) {
        Arrays.sort(order, Comparator.comparingLong(v -> {
          final int x = reps.get(v) / n;
          final int y = reps.get(v) % n;
          final int sign = negate ? -1 : 1;
          return (sign * 2L * x + tilt * (long) y) * n + y;
        }));
        final Sweep sweep = new Sweep(order, factors);
        if (best == null || sweep.mWidth < best.mWidth || sweep.mWidth == best.mWidth && sweep.mScore < best.mScore) {
          best = sweep;
        }
      }
    }
    return best;
  }

  private static List<List<Check>> compile(final Factor[] factors, final Sweep sweep, final int degree) {
    final List<List<Check>> checks = new ArrayList<>();
    for (int i = 0; i < factors.length; ++i) {
      checks.add(new ArrayList<>());
    }
    for (final Factor factor : factors) {
      final int start = sweep.mAssigned[factor.mCenter];
      checks.get(start).add(new Check(factor, sweep.mAssigned, sweep.mSlots, start, degree, sweep.mWidth <= Long.SIZE));
      for (final int v : Arrays.stream(factor.mNeighbors).distinct().toArray()) {
        final int time = sweep.mAssigned[v];
        if (time > start) {
          checks.get(time).add(new Check(factor, sweep.mAssigned, sweep.mSlots, time, degree, sweep.mWidth <= Long.SIZE));
        }
      }
    }
    return checks;
  }

  private Z packedCount(final Factor[] factors, final Sweep sweep, final List<List<Check>> checks) {
    PackedProfileCounts states = new PackedProfileCounts();
    states.add(0, 1, null);
    for (int k = 0; k < sweep.mOrder.length; ++k) {
      final long bit = 1L << sweep.mSlots[sweep.mOrder[k]];
      final List<Check> here = checks.get(k);
      final LiveProfile live = new LiveProfile(factors, sweep, k);
      final PackedProfileCounts next = new PackedProfileCounts();
      for (int j = 0; j < states.capacity(); ++j) {
        final long count = states.count(j);
        if (count != 0) {
          final long key = states.key(j);
          final Z large = count < 0 ? states.large(key) : null;
          advancePacked(next, here, live, key, count, large);
          advancePacked(next, here, live, key | bit, count, large);
        }
      }
      states = next;
    }
    return states.get(0);
  }

  private void advancePacked(final PackedProfileCounts states, final List<Check> checks, final LiveProfile live,
                             final long key, final long count, final Z large) {
    for (int j = 0; j < checks.size(); ++j) {
      if (!checks.get(j).valid(key, mDegree)) {
        return;
      }
    }
    states.add(live.reduce(key), count, large);
  }

  private Z exactCount(final Sweep sweep, final List<List<Check>> checks) {
    final Z[] remove = new Z[sweep.mOrder.length];
    Arrays.fill(remove, Z.ZERO);
    for (int v = 0; v < remove.length; ++v) {
      final int last = sweep.mLast[v];
      remove[last] = remove[last].setBit(sweep.mSlots[v]);
    }
    Map<Z, Z> states = Map.of(Z.ZERO, Z.ONE);
    for (int k = 0; k < remove.length; ++k) {
      final int slot = sweep.mSlots[sweep.mOrder[k]];
      final Z expired = remove[k];
      final List<Check> here = checks.get(k);
      final Map<Z, Z> next = new HashMap<>();
      states.forEach((key, count) -> {
        advance(next, here, key, expired, count);
        advance(next, here, key.setBit(slot), expired, count);
      });
      states = next;
    }
    return states.get(Z.ZERO);
  }

  private void advance(final Map<Z, Z> states, final List<Check> checks, final Z key, final Z remove, final Z count) {
    for (final Check check : checks) {
      if (!check.valid(key, mDegree)) {
        return;
      }
    }
    states.merge(key.andNot(remove), count, Z::add);
  }

  @Override
  public Z next() {
    final int n = ++mN;
    if (n == 0) {
      return Z.ONE;
    }
    final Map<Integer, Integer> orbits = new HashMap<>();
    final List<Integer> reps = new ArrayList<>();
    for (int x = 0; x < n; ++x) {
      for (int y = 0; x + y < n; ++y) {
        final int rep = representative(n, x, y, n - 1 - x - y);
        orbits.computeIfAbsent(rep, r -> {
          reps.add(r);
          return reps.size() - 1;
        });
      }
    }
    final Factor[] factors = new Factor[reps.size()];
    for (int i = 0; i < factors.length; ++i) {
      final int x = reps.get(i) / n;
      final int y = reps.get(i) % n;
      final int[] neighbors = new int[DX.length];
      int degree = 0;
      for (int k = 0; k < DX.length; ++k) {
        final int a = x + DX[k];
        final int b = y + DY[k];
        final int c = n - 1 - a - b;
        if (a >= 0 && b >= 0 && c >= 0) {
          neighbors[degree++] = orbits.get(representative(n, a, b, c));
        }
      }
      factors[i] = new Factor(i, Arrays.copyOf(neighbors, degree));
    }
    final Sweep sweep = chooseSweep(reps, factors, n);
    final List<List<Check>> checks = compile(factors, sweep, mDegree);
    return sweep.mWidth <= Long.SIZE ? packedCount(factors, sweep, checks) : exactCount(sweep, checks);
  }
}
