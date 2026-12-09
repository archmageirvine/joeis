package irvine.oeis.a269;

import irvine.oeis.DirectSequence;
import irvine.oeis.a071.A071574;
import irvine.oeis.a252.A252755;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A269857 Permutation of natural numbers: a(1) = 1; if n is an odd prime, a(n) = A250469(a(A026233(n))), else a(n) = 2*(a(A026233(n))).
 * @author Gregory Morse
 */
public class A269857 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A269857() {
    super(1, DirectSequence.create(new A252755()), new A071574());
  }
}
