package irvine.oeis.a214;

import irvine.oeis.MatulaBranchSequence;

/**
 * A214577 The Matula-Goebel numbers of the generalized Bethe trees. A generalized Bethe tree is a rooted tree in which vertices at the same level have the same degree.
 * @author Gregory Morse
 */
public class A214577 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A214577() {
    super(t -> t.size() > 1, v -> branches(v).distinct().count() <= 1);
  }
}
