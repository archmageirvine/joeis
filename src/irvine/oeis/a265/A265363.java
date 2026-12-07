package irvine.oeis.a265;

import irvine.oeis.DirectSequence;
import irvine.oeis.a263.A263273;
import irvine.oeis.a264.A264974;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A265363 Permutation of nonnegative integers: a(n) = A264974(A263273(n)).
 * @author Gregory Morse
 */
public class A265363 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A265363() {
    super(0, DirectSequence.create(new A264974()), new A263273());
  }
}
