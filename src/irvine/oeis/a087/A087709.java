package irvine.oeis.a087;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A087706 A087705/5.
 * @author Sean A. Irvine
 */
public class A087709 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A087709() {
    super(2, new A087708(), k -> k.divide(5));
  }
}
