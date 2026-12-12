package irvine.oeis.a251;

import irvine.math.z.ExactQuotient;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A251552 a(n) = (A251551(n)-1)/2.
 * @author Gregory Morse
 */
public class A251552 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A251552() {
    super(1, new A251551(), k -> ExactQuotient.divide(k.subtract(1), 2));
  }
}
