package irvine.oeis.a378;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A378762 a(n) = A378200(A378200(A378200(n))).
 * @author Gregory Morse
 */
public class A378762 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A378762() {
    super(1, DirectSequence.create(new A378684()), new A378200());
  }
}
