package irvine.oeis.a378;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A378684 a(n) = A378200(A378200(n)).
 * @author Gregory Morse
 */
public class A378684 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A378684() {
    super(1, DirectSequence.create(new A378200()), new A378200());
  }
}
