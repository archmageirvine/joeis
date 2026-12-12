package irvine.oeis.a169;

import irvine.math.z.ExactQuotient;
import irvine.oeis.a151.A151723;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A169779 Partial sums of A170898.
 * @author Gregory Morse
 */
public class A169779 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A169779() {
    super(0, new A151723().skip(2), k -> ExactQuotient.divide(k.subtract(1), 6));
  }
}
