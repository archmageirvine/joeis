package irvine.oeis.a172;

import irvine.math.z.ExactQuotient;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A172313 a(n) = A172309(n+1)/2.
 * @author Gregory Morse
 */
public class A172313 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A172313() {
    super(1, new A172309().skip(2), k -> ExactQuotient.divide(k, 2));
  }
}
