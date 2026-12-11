package irvine.oeis.a161;

import irvine.math.z.ExactQuotient;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A161332 a(n) = A161331(n)/2.
 * @author Gregory Morse
 */
public class A161332 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A161332() {
    super(0, new A161331(), k -> ExactQuotient.divide(k, 2));
  }
}
