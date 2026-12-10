package irvine.oeis.a087;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A087709 a(n) = A087708(n) / 5.
 * @author Sean A. Irvine
 */
public class A087709 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A087709() {
    super(2, new A087708(), k -> k.divide(5));
  }
}
