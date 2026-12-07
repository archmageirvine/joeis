package irvine.oeis.a383;

import irvine.oeis.DirectSequence;
import irvine.oeis.a378.A378762;
import irvine.oeis.a381.A381662;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A383589 a(n) = A378762(A381662(n)).
 * @author Gregory Morse
 */
public class A383589 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A383589() {
    super(1, DirectSequence.create(new A378762()), new A381662());
  }
}
