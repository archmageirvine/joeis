package irvine.oeis.a240;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a018.A018252;

/**
 * A240569 Primes of the form k(m) + k(m+2) where k(m) = A018252(m) (nonprimes), m &gt;= 1.
 * @author Gregory Morse
 */
public class A240569 extends Sequence1 {

  private final A018252 mNonprimes = new A018252();
  private Z mA = mNonprimes.next();
  private Z mB = mNonprimes.next();

  @Override
  public Z next() {
    while (true) {
      final Z c = mNonprimes.next();
      final Z sum = mA.add(c);
      mA = mB;
      mB = c;
      if (sum.isProbablePrime()) {
        return sum;
      }
    }
  }
}
