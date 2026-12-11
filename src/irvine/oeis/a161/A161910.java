package irvine.oeis.a161;

import irvine.math.z.ExactQuotient;
import irvine.oeis.a160.A160120;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A161910 Y-toothpick sequence starting at the corner of an infinite hexagon from which protrudes a half toothpick with an angle = Pi/6.
 * @author Gregory Morse
 */
public class A161910 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A161910() {
    super(0, new A160120().skip(), k -> ExactQuotient.divide(k.subtract(1), 3));
  }
}
