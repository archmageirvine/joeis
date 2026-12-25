package irvine.oeis.a356;

import irvine.oeis.recur.SeparableHafnianSequence;

/**
 * A356481 a(n) is the hafnian of a symmetric Toeplitz matrix M(2*n) whose first row consists of 1, 2, ..., 2*n.
 * @author Gregory Morse
 */
public class A356481 extends SeparableHafnianSequence {

  /** Construct the sequence. */
  public A356481() {
    super(i -> 1L - i, j -> j);
  }
}
