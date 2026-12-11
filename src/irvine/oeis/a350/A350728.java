package irvine.oeis.a350;

import irvine.math.z.ExactQuotient;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A350728 a(n) = A350633(n)/4.
 * @author Gregory Morse
 */
public class A350728 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A350728() {
    super(2, new A350633().skip(2), k -> ExactQuotient.divide(k, 4));
  }
}
