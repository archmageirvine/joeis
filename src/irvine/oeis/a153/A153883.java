package irvine.oeis.a153;

import irvine.math.z.ExactQuotient;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A153883 a(n) = A153880(n)/2.
 * @author Gregory Morse
 */
public class A153883 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A153883() {
    super(0, new A153880(), k -> ExactQuotient.divide(k, 2));
  }
}
