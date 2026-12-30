package irvine.oeis.a077;

import irvine.math.z.Z;

/**
 * A077484 Probability P(n) of the occurrence of a 2D self-trapping walk of length n: Exponent of 2 in the denominator.
 * @author Gregory Morse
 */
public class A077484 extends A077483 {

  @Override
  public Z next() {
    return Z.valueOf(probability().den().getLowestSetBit());
  }
}
