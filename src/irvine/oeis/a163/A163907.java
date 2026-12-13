package irvine.oeis.a163;

import irvine.oeis.transform.DirectTransformSequence;

/**
 * A163907 Permutation A163905 shown in N x N grid.
 * @author Gregory Morse
 */
public class A163907 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A163907() {
    super(0, new A163355(), new A163357());
  }
}
