package irvine.oeis.a357;

import irvine.oeis.recur.SeparableHafnianSequence;

/**
 * A357279 a(n) is the hafnian of the 2n X 2n symmetric matrix defined by M[i, j] = i + j - 1.
 * @author Gregory Morse
 */
public class A357279 extends SeparableHafnianSequence {

  /** Construct the sequence. */
  public A357279() {
    super(i -> i - 1L, j -> j);
  }
}
