package irvine.oeis.a151;

import irvine.math.z.ExactQuotient;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A151778 a(n) = A151777(n)/12.
 * @author Gregory Morse
 */
public class A151778 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A151778() {
    super(2, new A151777().skip(), k -> ExactQuotient.divide(k, 12));
  }
}
