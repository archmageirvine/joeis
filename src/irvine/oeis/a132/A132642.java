package irvine.oeis.a132;

import irvine.oeis.a000.A000396;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A132642 Perfect number P(n) raised to power P(n).
 * @author Georg Fischer
 */
public class A132642 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A132642() {
    super(1, new A000396(), p -> p.pow(p));
  }
}
