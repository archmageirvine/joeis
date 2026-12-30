package irvine.math.group;

import irvine.math.api.Ring;
import irvine.math.polynomial.CycleIndex;
import irvine.math.polynomial.HararyMultiply;
import irvine.math.polynomial.MultivariateMonomial;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Cycle index for affine group from precomputed data.
 * @author Sean A. Irvine
 */
public final class AffineGroupCycleIndex {

  private AffineGroupCycleIndex() {
  }

  private static MultivariateMonomial hypercompanionCycleTypeAff(final int i, final int p, final int q) {
    int e = 1;
    while (i > e) {
      e *= p;
    }
    return MultivariateMonomial.create(e, Z.valueOf(q).pow(i - 1).divide(e), new Q(Z.valueOf(q).pow(i - 2).multiply(q - 1)));
  }

  private static final GeneralLinearCycleIndex.CycleTypeInterface AG_CYCLE_TYPE = (d, exp, mu, p, q) -> {
    CycleIndex res = CycleIndex.ONE.copy();
    res.setName("");
    if (d != 1 || (q != 2 && exp != 1)) {
      for (int i = 1; i < mu.length; ++i) {
        if (mu[i] != 0) {
          final MultivariateMonomial hct = GeneralLinearCycleIndex.hypercompanionCycleType(d, exp, i, p, q);
          hct.setCoefficient(Z.valueOf(q).pow(d * (long) i));
          final CycleIndex hilf1 = new CycleIndex("", hct).pow(HararyMultiply.OP, mu[i], Integer.MAX_VALUE);
          res = res.op(HararyMultiply.OP, hilf1);
        }
      }
    } else {
      for (int i = 1; i < mu.length; ++i) {
        if (mu[i] != 0) {
          final MultivariateMonomial hct = GeneralLinearCycleIndex.hypercompanionCycleType(d, exp, i, p, q);
          hct.setCoefficient(Z.valueOf(q).pow(i - 1));
          final CycleIndex t = new CycleIndex("", hct);
          final MultivariateMonomial hctAff = hypercompanionCycleTypeAff(i + 1, p, q);
          t.add(hctAff);
          final CycleIndex hilf1 = t.pow(HararyMultiply.OP, mu[i], Integer.MAX_VALUE);
          res = res.op(HararyMultiply.OP, hilf1);
        }
      }
    }
    res.multiply(new Q(Z.ONE, GeneralLinearCycleIndex.kung(d, mu, q)));
    return res;
  };

  /**
   * Construct the cycle index for <code>AG(k,fld)</code>
   * @param k order
   * @param fld field
   * @return cycle index
   */
  public static CycleIndex cycleIndex(final int k, final Ring<?> fld) {
    final CycleIndex res = GeneralLinearCycleIndex.cycleIndex(k, fld, AG_CYCLE_TYPE);
    final int q = fld.size().intValueExact();
    res.multiply(new Q(Z.ONE, Z.valueOf(q).pow(k)));
    res.setName("AG(" + k + "," + q + ")");
    return res;
  }

  /**
   * Return the cycle index of <code>AG_n(Z_2)</code>.
   * @param n index
   * @return cycle index
   */
  public static CycleIndex cycleIndex(final int n) {
    return cycleIndex(n, new GaloisField(2));
  }

  // A translation on a unipotent block of size t outside the image of
  // A - I produces cycles of length the first power of two greater than t.
  private static CycleIndex translated(final int[] mu, final int t) {
    CycleIndex index = CycleIndex.ONE.copy();
    for (int i = 1; i < mu.length; ++i) {
      final int count = mu[i] - (i == t ? 1 : 0);
      if (count > 0) {
        final MultivariateMonomial m = GeneralLinearCycleIndex.hypercompanionCycleType(1, 1, i, 2, 2);
        index = index.op(HararyMultiply.OP, new CycleIndex("", m).pow(HararyMultiply.OP, count, Integer.MAX_VALUE));
      }
    }
    if (t > 0) {
      final int length = Integer.highestOneBit(t) * 2;
      final MultivariateMonomial m = MultivariateMonomial.create(length, Z.ONE.shiftLeft(t).divide(length), Q.ONE);
      index = index.op(HararyMultiply.OP, new CycleIndex("", m));
    }
    return index;
  }

  private static int blocks(final int[] mu, final int min) {
    int count = 0;
    for (int i = min; i < mu.length; ++i) {
      count += mu[i];
    }
    return count;
  }

  /**
   * Cycle index on binary vectors for transformations whose linear part
   * fixes a specified nonzero vector.
   * @param n dimension
   * @param affine include translations
   * @return cycle index
   */
  public static CycleIndex stabilizer(final int n, final boolean affine) {
    // Average over the distinguished vector. A linear part with b blocks
    // for eigenvalue 1 fixes 2^b - 1 nonzero vectors.
    final GaloisField field = new GaloisField(2);
    final CycleIndex index = GeneralLinearCycleIndex.cycleIndex(n, field, (d, exp, mu, p, q) -> {
      final CycleIndex part = (affine ? AG_CYCLE_TYPE : GeneralLinearCycleIndex.GL_CYCLE_TYPE).cycleTypePolyPart(d, exp, mu, p, q);
      if (d == 1) {
        part.multiply(new Q(Z.ONE.shiftLeft(blocks(mu, 1))));
      }
      return part;
    });
    if (affine) {
      index.multiply(new Q(Z.ONE, Z.ONE.shiftLeft(n)));
    }
    index.subtract(affine ? cycleIndex(n, field) : GeneralLinearCycleIndex.cycleIndex(n, field));
    return index;
  }

  /**
   * Count binary functions modulo affine input substitutions and addition
   * of an affine function.
   * @param n number of variables
   * @return number of orbits
   */
  public static Z affineFunctionOrbits(final int n) {
    final CycleIndex index = GeneralLinearCycleIndex.cycleIndex(n, new GaloisField(2), (d, exp, mu, p, q) -> {
      if (d != 1) {
        return GeneralLinearCycleIndex.GL_CYCLE_TYPE.cycleTypePolyPart(d, exp, mu, p, q);
      }
      final int b = blocks(mu, 1);
      final Z divisor = GeneralLinearCycleIndex.kung(d, mu, q).shiftLeft(b);
      final CycleIndex sum = new CycleIndex();
      // Group translations modulo the image of A - I by the largest
      // block t with nonzero component. Smaller components are arbitrary.
      for (int t = 0; t < mu.length; ++t) {
        if (t == 0 || mu[t] > 0) {
          final int period = t == 0 ? 1 : 2 * Integer.highestOneBit(t);
          final Z choices = t == 0 ? Z.ONE : Z.ONE.shiftLeft(mu[t]).subtract(1).shiftLeft(b - blocks(mu, t));
          // The added affine function must sum to zero on every orbit.
          // In homogeneous coordinates the orbit sums span one dimension
          // per block of size >= period, plus the extended translation
          // block if its size t + 1 equals the period.
          final int rank = blocks(mu, period) + (t + 1 == period ? 1 : 0);
          final CycleIndex term = translated(mu, t);
          term.multiply(new Q(choices.multiply2(), divisor.shiftLeft(rank)));
          sum.add(term);
        }
      }
      return sum;
    });
    // With no eigenvalue 1 the unique fixed point gives one constraint.
    return index.apply(1).divide(2).toZ();
  }

  /**
   * Print cycle index.
   * @param args cycle index to print.
   */
  public static void main(final String[] args) {
    System.out.println(cycleIndex(Integer.parseInt(args[0]), new GaloisField(args.length <= 1 ? 2 : Integer.parseInt(args[1]))));
  }
}
