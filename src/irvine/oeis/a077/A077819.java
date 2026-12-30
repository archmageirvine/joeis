package irvine.oeis.a077;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A077819 a(n) is the exponent of 3 in the denominator of the probability P(n) of the occurrence of a 3-dimensional self-trapping walk of length n.
 * @author Gregory Morse
 */
public class A077819 extends A077818 {

  @Override
  public Z next() {
    return Functions.VALUATION.z(probability().den(), Z.THREE);
  }
}
