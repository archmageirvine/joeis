package irvine.oeis.a066;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A066724 a(1) = 1, a(2) = 2; for n &gt; 1, a(n) is the least integer &gt; a(n-1) such that the products a(i)*a(j) for 1 &lt;= i &lt; j &lt;= n are all distinct.
 * @author Sean A. Irvine
 */
public class A066724 extends Sequence1 {

  private final HashSet<Z> mTerms = new HashSet<>();
  private final HashMap<Z, ArrayList<Z>> mQuotients = new HashMap<>();
  private final boolean mSquares;
  private Z mN = Z.ZERO;

  protected A066724(final boolean squares) {
    mSquares = squares;
  }

  /** Construct the sequence. */
  public A066724() {
    this(false);
  }

  private boolean forbidden(final Z n, final Z[] divisors) {
    // n*a = b*c iff n = d*e, b = d*u, c = e*v and a = u*v for some split.
    // Since b,c < n, neither factor of the split can be 1.
    for (final Z d : divisors) {
      final Z e = n.divide(d);
      if (!Z.ONE.equals(d) && d.compareTo(e) <= 0) {
        final ArrayList<Z> left = mQuotients.get(d);
        final ArrayList<Z> right = mQuotients.get(e);
        if (left != null && right != null) {
          for (final Z u : left) {
            for (final Z v : right) {
              if (mTerms.contains(u.multiply(v)) && (mSquares || !d.multiply(u).equals(e.multiply(v)))) {
                return true;
              }
            }
          }
        }
      }
    }
    return false;
  }

  @Override
  public Z next() {
    Z[] divisors;
    do {
      mN = mN.add(1);
      divisors = Jaguar.factor(mN).divisors();
    } while (forbidden(mN, divisors));
    for (final Z d : divisors) {
      if (!Z.ONE.equals(d)) {
        mQuotients.computeIfAbsent(d, k -> new ArrayList<>()).add(mN.divide(d));
      }
    }
    mTerms.add(mN);
    return mN;
  }
}
