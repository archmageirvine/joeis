package irvine.oeis.a087;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A087706 A087705/5.
11
 * @author Sean A. Irvine
 */
public class A087706 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A087706() {
    super(2, new A087705(), k -> k.divide(5));
  }
}
