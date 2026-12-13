package irvine.oeis.a163;

import irvine.oeis.transform.DirectTransformSequence;

/**
 * A163334 Peano curve in an n X n grid, starting rightwards from the top left corner, listed antidiagonally as A(0,0), A(0,1), A(1,0), A(0,2), A(1,1), A(2,0), ... .
 * @author Gregory Morse
 */
public class A163334 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A163334() {
    super(0, new A163332(), new A163328());
  }
}
