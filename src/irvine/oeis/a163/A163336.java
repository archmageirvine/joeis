package irvine.oeis.a163;

import irvine.oeis.triangle.Transpose;

/**
 * A163336 Peano curve in an n X n grid, starting downwards from the top left corner, listed antidiagonally as A(0,0), A(0,1), A(1,0), A(0,2), A(1,1), A(2,0), ...
 * @author Gregory Morse
 */
public class A163336 extends Transpose {

  /** Construct the sequence. */
  public A163336() {
    super(new A163334());
  }
}
