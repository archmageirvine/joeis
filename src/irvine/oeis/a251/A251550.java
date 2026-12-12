package irvine.oeis.a251;

import irvine.math.z.ExactQuotient;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A251550 a(n) = (A251549(n)-1)/2.
 * @author Gregory Morse
 */
public class A251550 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A251550() {
    super(1, new A251549(), k -> ExactQuotient.divide(k.subtract(1), 2));
  }
}
