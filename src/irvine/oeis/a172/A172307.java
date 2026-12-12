package irvine.oeis.a172;

import irvine.math.z.ExactQuotient;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A172307 a(n) = A172305(n)/2.
 * @author Gregory Morse
 */
public class A172307 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A172307() {
    super(0, new A172305(), k -> ExactQuotient.divide(k, 2));
  }
}
