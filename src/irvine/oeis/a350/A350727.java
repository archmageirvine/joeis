package irvine.oeis.a350;

import irvine.math.z.ExactQuotient;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A350727 a(n) = (A350632(n) - 1) / 4.
 * @author Gregory Morse
 */
public class A350727 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A350727() {
    super(1, new A350632().skip(), k -> ExactQuotient.divide(k.subtract(1), 4));
  }
}
