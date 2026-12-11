package irvine.oeis.a160;

import irvine.math.z.ExactQuotient;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A160123 a(n) = A160121(n+1)/3.
 * @author Gregory Morse
 */
public class A160123 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A160123() {
    super(1, new A160121().skip(), k -> ExactQuotient.divide(k, 3));
  }
}
