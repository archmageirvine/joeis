package irvine.oeis.a265;

import irvine.oeis.DirectSequence;
import irvine.oeis.a264.A264974;
import irvine.oeis.a264.A264989;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A265362 Permutation of nonnegative integers: a(n) = A264989(A264974(n)).
 * @author Gregory Morse
 */
public class A265362 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A265362() {
    super(0, DirectSequence.create(new A264989()), new A264974());
  }
}
