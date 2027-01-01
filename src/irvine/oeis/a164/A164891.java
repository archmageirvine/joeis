package irvine.oeis.a164;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A164891 Base 10 representation of the string formed by prepending primes in base 2.
 * @author Gregory Morse
 */
public class A164891 extends A000040 {

  private Z mValue = Z.ZERO;

  @Override
  public Z next() {
    final Z n = super.next();
    mValue = n.shiftLeft(mValue.bitLength()).add(mValue);
    return mValue;
  }
}
