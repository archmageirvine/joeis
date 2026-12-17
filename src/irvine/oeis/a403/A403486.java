package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001608;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A403486 Exponent of the highest power of 2 dividing P(n) + 1, where P(n) = A001608(n) is the n-th Perrin number.
 * @author Gregory Morse
 */
public class A403486 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A403486() {
    super(0, new A001608(), k -> Functions.VALUATION.z(k.add(1), Z.TWO));
  }
}
