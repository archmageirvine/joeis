package irvine.oeis.a163;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A163333 Self-inverse permutation of integers: A163327-conjugate of A163332.
 * @author Gregory Morse
 */
public class A163333 extends DirectTransformSequence {

  private static final DirectSequence SWAP = new A163327();

  /** Construct the sequence. */
  public A163333() {
    super(0, new A163332(), new A163327(), (n, v) -> SWAP.a(v));
  }
}
