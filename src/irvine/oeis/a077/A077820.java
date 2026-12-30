package irvine.oeis.a077;

import irvine.math.z.Z;

/**
 * A077820 a(n) is the exponent of 2 in the denominator of the probability P(n) of the occurrence of a 3-dimensional self-trapping walk of length n.
 * @author Gregory Morse
 */
public class A077820 extends A077818 {

  @Override
  public Z next() {
    return Z.valueOf(probability().den().getLowestSetBit());
  }
}
