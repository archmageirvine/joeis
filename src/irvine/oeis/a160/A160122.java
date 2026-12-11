package irvine.oeis.a160;

import irvine.math.z.ExactQuotient;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A160122 a(n) = A160121(n+1)*2/3.
 * @author Gregory Morse
 */
public class A160122 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A160122() {
    super(1, new A160121().skip(), k -> ExactQuotient.divide(k.multiply(2), 3));
  }
}
