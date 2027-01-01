package irvine.oeis.a284;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A284262 a(n) = where A284259 for the first time obtains value n (positions of its records).
 * @author Gregory Morse
 */
public class A284262 extends Sequence0 {

  private final A284263 mShift = new A284263();
  private long mN = -1;

  @Override
  public Z next() {
    final long shift = mShift.next().longValueExact();
    ++mN;
    return Functions.PRIMORIAL_COUNT.z(shift + mN).divide(Functions.PRIMORIAL_COUNT.z(shift));
  }
}
