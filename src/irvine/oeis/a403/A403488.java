package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000930;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A403488 Exponent of the highest power of 3 dividing A000930(n-1) - 1.
 * @author Gregory Morse
 */
public class A403488 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A403488() {
    super(4, new A000930().skip(3), k -> Functions.VALUATION.z(k.subtract(1), Z.THREE));
  }
}
