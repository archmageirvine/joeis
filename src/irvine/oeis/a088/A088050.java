package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002113;

/**
 * A088050 Primes arising as successive differences in A088049. a(n) = A088049(n+1)-A088049(n).
 * @author Sean A. Irvine
 */
public class A088050 extends Sequence1 {

  private final Sequence mPalindromes = new A002113().skip(2);
  private Z mA = Z.ONE;

  @Override
  public Z next() {
    final Z t = mA;
    while (true) {
      mA = mPalindromes.next();
      final Z d = mA.subtract(t);
      if (d.isProbablePrime()) {
        return d;
      }
    }
  }
}
