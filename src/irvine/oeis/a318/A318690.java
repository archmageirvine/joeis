package irvine.oeis.a318;

import irvine.oeis.MatulaBranchSequence;

/**
 * A318690 Matula-Goebel numbers of powerful uniform rooted trees.
 * @author Gregory Morse
 */
public class A318690 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A318690() {
    super(v -> v.outdegree() <= 1 || uniformPower(v));
  }
}
