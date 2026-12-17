package irvine.oeis.a316;

import irvine.oeis.MatulaBranchSequence;

/**
 * A316494 Matula-Goebel numbers of locally disjoint rooted identity trees, meaning no branch overlaps any other branch of the same root.
 * @author Gregory Morse
 */
public class A316494 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A316494() {
    super(v -> identity(v) && disjoint(v));
  }
}
