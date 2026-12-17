package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000931;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A403487 Exponent of the highest power of 2 dividing P(n) - 1, where P(n) = A000931(n+5) is the (n+5)-th Padovan number.
 * @author Gregory Morse
 */
public class A403487 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A403487() {
    super(3, new A000931().skip(8), k -> Functions.VALUATION.z(k.subtract(1), Z.TWO));
  }
}
