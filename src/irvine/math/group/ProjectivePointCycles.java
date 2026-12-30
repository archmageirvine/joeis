package irvine.math.group;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.polynomial.CycleIndex;
import irvine.math.polynomial.MultivariateMonomial;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Cycle index on projective points, omitting cycles longer than the requested degree.
 * @author Gregory Morse
 */
public final class ProjectivePointCycles {

  private final int mQ;
  private final int mLimit;
  private final int[] mDimensions;
  private final CycleIndex mIndex = new CycleIndex();

  // An irreducible primary component and its contribution to the dimensions
  // of the scalar eigenspaces of each power of the transformation.
  private static final class Block {
    private final int mSize;
    private final Z mCentralizer;
    private final int[] mEffect;
    private final int mType;

    private Block(final int size, final Z centralizer, final int[] effect, final int type) {
      mSize = size;
      mCentralizer = centralizer;
      mEffect = effect;
      mType = type;
    }
  }

  private final List<Block> mBlocks = new ArrayList<>();
  private final List<Integer> mAvailable = new ArrayList<>();

  private void addType(final int rank, final int d, final int period, final int phase, final int count, final int characteristic) {
    final int type = mAvailable.size();
    mAvailable.add(count);
    for (int h = 1; h * d <= rank; ++h) {
      final IntegerPartition partitions = new IntegerPartition(h);
      int[] part;
      while ((part = partitions.next()) != null) {
        final int[] mu = new int[h + 1];
        IntegerPartition.toCountForm(part, mu);
        final int[] effect = new int[mDimensions.length];
        for (int i = period; i <= mLimit; i += period) {
          int power = 1;
          while (i / power % characteristic == 0) {
            power *= characteristic;
          }
          final int pos = (i - 1) * (mQ - 1) + phase * (i / period) % (mQ - 1);
          for (final int b : part) {
            effect[pos] += d * Math.min(power, b);
          }
        }
        mBlocks.add(new Block(d * h, GeneralLinearCycleIndex.kung(d, mu, mQ), effect, type));
      }
    }
  }

  private ProjectivePointCycles(final int rank, final int q, final int limit) {
    mQ = q;
    mLimit = limit;
    mDimensions = new int[limit * (q - 1)];
    final int characteristic = Jaguar.factor(q).leastPrimeFactor().intValueExact();
    final Set<Z> seen = new HashSet<>();
    for (int d = 1; d <= rank; ++d) {
      for (final Z e : Jaguar.factor(Z.valueOf(q).pow(d).subtract(1)).divisors()) {
        if (seen.add(e)) {
          // A root of order e first becomes a scalar after e/g powers.
          // Its scalar then has order g, uniformly among the phi(g) choices.
          final int g = e.gcd(Z.valueOf(q - 1)).intValueExact();
          final int period = e.divide(g).min(Z.valueOf(limit + 1)).intValueExact();
          final int count = Functions.PHI.z(e).divide(d).divide(Functions.PHI.l(g)).intValueExact();
          for (int j = 0; j < g; ++j) {
            if (Functions.GCD.i(j, g) == 1) {
              addType(rank, d, period, j * ((q - 1) / g), count, characteristic);
            }
          }
        }
      }
    }
    visit(rank, 0, 0, Q.ONE);
  }

  private void record(final Q weight) {
    final MultivariateMonomial term = new MultivariateMonomial();
    term.setCoefficient(weight);
    final Z[] shorter = new Z[mLimit + 1];
    Arrays.fill(shorter, Z.ZERO);
    for (int i = 1; i <= mLimit; ++i) {
      Z fixed = Z.ZERO;
      for (int j = 0; j < mQ - 1; ++j) {
        final int dim = mDimensions[(i - 1) * (mQ - 1) + j];
        if (dim > 0) {
          fixed = fixed.add(Z.valueOf(mQ).pow(dim).subtract(1));
        }
      }
      final Z exact = fixed.divide(mQ - 1).subtract(shorter[i]);
      if (!exact.isZero()) {
        term.add(i, exact.divide(i));
        for (int j = 2 * i; j <= mLimit; j += i) {
          shorter[j] = shorter[j].add(exact);
        }
      }
    }
    mIndex.add(term);
  }

  private void visit(final int left, final int start, final int repeats, final Q weight) {
    if (left == 0) {
      record(weight);
      return;
    }
    for (int i = start; i < mBlocks.size(); ++i) {
      final Block block = mBlocks.get(i);
      final int available = mAvailable.get(block.mType);
      if (available > 0 && block.mSize <= left) {
        final int copies = i == start ? repeats + 1 : 1;
        mAvailable.set(block.mType, available - 1);
        for (int j = 0; j < mDimensions.length; ++j) {
          mDimensions[j] += block.mEffect[j];
        }
        visit(left - block.mSize, i, copies, weight.multiply(available).divide(block.mCentralizer.multiply(copies)));
        for (int j = 0; j < mDimensions.length; ++j) {
          mDimensions[j] -= block.mEffect[j];
        }
        mAvailable.set(block.mType, available);
      }
    }
  }

  /**
   * Count cycles in the projective action using rational canonical types.
   * @param rank vector space dimension
   * @param q field size
   * @param limit largest cycle length retained
   * @return truncated cycle index
   */
  public static CycleIndex cycleIndex(final int rank, final int q, final int limit) {
    return new ProjectivePointCycles(rank, q, limit).mIndex;
  }
}
