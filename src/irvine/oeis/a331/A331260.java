package irvine.oeis.a331;

import irvine.math.z.Z;

/**
 * A331260 Denominator of harmonic mean of 3 consecutive primes. Numerators are A331259.
 * @author Gregory Morse
 */
public class A331260 extends A331259 {

  @Override
  public Z next() {
    return nextMean().den();
  }
}
