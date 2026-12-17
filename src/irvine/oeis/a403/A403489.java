package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000930;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A403489 Exponent of the highest power of 3 dividing A000930(n-1) + 1.
 * @author Gregory Morse
 */
public class A403489 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A403489() {
    super(1, new A000930(), k -> Functions.VALUATION.z(k.add(1), Z.THREE));
  }
}
