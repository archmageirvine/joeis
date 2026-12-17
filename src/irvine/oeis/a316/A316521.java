package irvine.oeis.a316;

import irvine.oeis.MatulaBranchSequence;

/**
 * A316521 Matula-Goebel numbers of rooted trees where all terminal rooted subtrees are either constant or strict.
 * @author Gregory Morse
 */
public class A316521 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A316521() {
    super(v -> identity(v) || branches(v).distinct().count() == 1);
  }
}
