package irvine.oeis.a357;

import irvine.oeis.recur.SeparableHafnianSequence;

/**
 * A357503 a(n) is the hafnian of the 2n X 2n symmetric matrix whose element (i,j) equals abs(i-j).
 * @author Gregory Morse
 */
public class A357503 extends SeparableHafnianSequence {

  /** Construct the sequence. */
  public A357503() {
    super(i -> -(long) i, j -> j);
  }
}
