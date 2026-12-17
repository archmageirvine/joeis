package irvine.oeis.a316;

import irvine.oeis.MatulaBranchSequence;

/**
 * A316467 Matula-Goebel numbers of locally stable rooted identity trees, meaning no branch is a subset of any other branch of the same root.
 * @author Gregory Morse
 */
public class A316467 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A316467() {
    super(v -> identity(v) && stable(v));
  }
}
