package irvine.oeis.a220;

import irvine.math.z.Z;

/**
 * A220138 Denominator of the fraction of Fibonacci numbers divisible by n.
 * @author Gregory Morse
 */
public class A220138 extends A220137 {

  @Override
  public Z next() {
    return nextFraction().den();
  }
}
