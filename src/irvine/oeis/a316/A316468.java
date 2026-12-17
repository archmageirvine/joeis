package irvine.oeis.a316;

import irvine.oeis.MatulaBranchSequence;

/**
 * A316468 Matula-Goebel numbers of locally stable rooted trees, meaning no branch is a submultiset of any other branch of the same root.
 * @author Gregory Morse
 */
public class A316468 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A316468() {
    super(v -> stable(v));
  }
}
