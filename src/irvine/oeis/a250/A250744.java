package irvine.oeis.a250;

import irvine.math.z.Z;

/**
 * A250744 Denominator of the harmonic mean of the first n positive Fibonacci numbers.
 * @author Gregory Morse
 */
public class A250744 extends A250743 {

  @Override
  public Z next() {
    return nextMean().den();
  }
}
