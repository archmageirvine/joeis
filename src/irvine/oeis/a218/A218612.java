package irvine.oeis.a218;

import irvine.oeis.DirectSequence;
import irvine.oeis.a213.A213730;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A218612 Numbers which are the roots of distinct not-previously-encountered side-trees ("tendrils") sprouting from the side of the infinite beanstalk (see A213730).
 * @author Gregory Morse
 */
public class A218612 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A218612() {
    super(1, DirectSequence.forceCreate(0, new A213730()), new A218611());
  }
}
