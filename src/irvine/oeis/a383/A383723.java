package irvine.oeis.a383;

import irvine.oeis.DirectSequence;
import irvine.oeis.a376.A376214;
import irvine.oeis.a378.A378762;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A383723 a(n) = A378762(A376214(n)).
 * @author Gregory Morse
 */
public class A383723 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A383723() {
    super(1, DirectSequence.create(new A378762()), new A376214());
  }
}
