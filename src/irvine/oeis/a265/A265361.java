package irvine.oeis.a265;

import irvine.oeis.DirectSequence;
import irvine.oeis.a264.A264974;
import irvine.oeis.a264.A264989;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A265361 Permutation of nonnegative integers: a(n) = A264974(A264989(n)).
 * @author Gregory Morse
 */
public class A265361 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A265361() {
    super(0, DirectSequence.create(new A264974()), new A264989());
  }
}
