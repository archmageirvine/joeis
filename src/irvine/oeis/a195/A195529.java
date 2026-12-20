package irvine.oeis.a195;

import irvine.oeis.a036.A036691;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A195529 Ultracompositorial: Compositorials raised to the power of themselves.
 * @author Georg Fischer
 */
public class A195529 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A195529() {
    super(0, new A036691(), t -> t.pow(t));
  }
}
