package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.TreeSet;

/**
 * A261078 Semiprimes p*q such that q = p + 2^k for some k &gt;= 0.
 * @author Gregory Morse
 */
public class A261078 extends Sequence1 {

  private final TreeSet<Z> mTerms = new TreeSet<>();
  private Z mLimit = Z.ONE;

  protected boolean accept(final Z p, final Z q) {
    return true;
  }

  @Override
  public Z next() {
    while (mTerms.isEmpty()) {
      final Z lower = mLimit;
      mLimit = lower.multiply2();
      for (Z p = Z.TWO; p.square().compareTo(mLimit) < 0; p = Functions.NEXT_PRIME.z(p)) {
        for (Z d = Z.ONE; ; d = d.multiply2()) {
          final Z q = p.add(d);
          final Z n = p.multiply(q);
          if (n.compareTo(mLimit) >= 0) {
            break;
          }
          if (n.compareTo(lower) >= 0 && accept(p, q) && q.isProbablePrime()) {
            mTerms.add(n);
          }
        }
      }
    }
    return mTerms.pollFirst();
  }
}
