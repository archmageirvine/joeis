package irvine.oeis.a382;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A382493 a(n) is the 2-adic valuation of the least number that has exactly n 3-smooth divisors.
 * @author Gregory Morse
 */
public class A382493 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A382493() {
    super(1, new A382492(), k -> Functions.VALUATION.z(k, Z.TWO));
  }
}
