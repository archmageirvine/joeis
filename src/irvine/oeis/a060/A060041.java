package irvine.oeis.a060;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.partition.IntegerPartition;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A060041 Certain numbers a(n) related to Gromov-Witten invariants N_n in dimension n (see formula (7.45) on p. 202 of Cox and Katz).
 * @author Sean A. Irvine
 */
public class A060041 extends AbstractSequence {

  /** Construct the sequence. */
  public A060041() {
    super(0);
  }

  private static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  private final List<Z> mA = new ArrayList<>();
  private final List<Q> mB = new ArrayList<>();
  private final List<Z> mD = new ArrayList<>();
  private final List<Z> mW = new ArrayList<>();
  private final List<Z> mLog = new ArrayList<>();
  private final List<Z> mTerms = new ArrayList<>();
  private int mN = -1;

  /**
   * Polynomial reversion supporting non-unit <code>x^1</code> coefficient.
   * @param poly polynomial
   * @param degree degree of reversion
   * @return reversion
   */
  public static Polynomial<Q> reversion(final Polynomial<Q> poly, final int degree) {
    final Q c1 = poly.coeff(1);
    final Q inverseC1 = c1.reciprocal();
    final Polynomial<Q> w = RING.empty();
    w.add(Q.ZERO);
    w.add(inverseC1);
    final List<Q> aa = new ArrayList<>();
    for (int k = 2; k <= degree; ++k) {
      aa.add(poly.get(k).multiply(inverseC1));
    }
    Q invk = inverseC1;
    for (int k = 2; k <= degree; ++k) {
      invk = invk.multiply(inverseC1);
      final IntegerPartition part = new IntegerPartition(k - 1);
      final int[] j = new int[k];
      int[] p;
      Q term = Q.ZERO;
      while ((p = part.next()) != null) {
        IntegerPartition.toCountForm(p, j);
        final int sum = Functions.SUM.i(j);
        Q prod = Q.ONE;
        for (int i = 1; i < j.length; ++i) {
          if (j[i] > 0) {
            prod = prod.multiply(aa.get(i - 1).pow(j[i])).divide(Functions.FACTORIAL.z(j[i]));
          }
        }
        Z pr = Z.ONE;
        for (int u = k; u < k + sum; ++u) {
          pr = pr.multiply(u);
        }
        prod = prod.multiply(pr);
        term = term.signedAdd((sum & 1) == 0, prod);
      }
      w.add(term.multiply(invk).divide(k));
    }
    return w;
  }

  // Mirror map q = x exp(B), with A = Sum (5k)! x^k / k!^5
  // and B = 5 Sum [x^k]A (H(5k)-H(k)) x^k / A.
  private void update(final int n) {
    final Z a = Functions.FACTORIAL.z(5 * n).divide(Functions.FACTORIAL.z(n).pow(5));
    mA.add(a);
    Q b = Rationals.SINGLETON.sum(n + 1, 5L * n, j -> new Q(1, j)).multiply(a).multiply(5);
    for (int k = 1; k < n; ++k) {
      b = b.subtract(mB.get(k).multiply(mA.get(n - k)));
    }
    mB.add(b);
    // D = x q'/q, W = A D. Both have integral coefficients.
    mD.add(n == 0 ? Z.ONE : b.num().multiply(n).divide(b.den()));
    Z w = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      w = w.add(mD.get(k).multiply(mA.get(n - k)));
    }
    mW.add(w);
    Z log = w.multiply(n);
    for (int k = 1; k < n; ++k) {
      log = log.subtract(mLog.get(k).multiply(mW.get(n - k)));
    }
    mLog.add(log);
  }

  @Override
  public Z next() {
    update(++mN);
    // Change variables from q to x in the residue:
    // [q^n] 5/(A^2 D^3 (1-3125x)) = [x^n] 5 exp(-n B)/(W^2 (1-3125x)).
    // Extract the latter coefficient by logarithmic differentiation.
    final Z[] d = new Z[mN + 1];
    final Z[] c = new Z[mN + 1];
    c[0] = Z.FIVE;
    Z power = Z.ONE;
    for (int k = 1; k <= mN; ++k) {
      power = power.multiply(3125);
      d[k] = power.subtract(mLog.get(k).multiply2()).subtract(mD.get(k).multiply(mN));
      Z sum = Z.ZERO;
      for (int j = 1; j <= k; ++j) {
        sum = sum.add(d[j].multiply(c[k - j]));
      }
      c[k] = sum.divide(k);
    }
    mTerms.add(c[mN]);
    return mN == 0 ? Z.FIVE : Integers.SINGLETON.sumdiv(mN, k -> mTerms.get(k.intValue()).multiply(Functions.MOBIUS.i(mN / k))).divide(Z.valueOf(mN).pow(3));
  }
}
