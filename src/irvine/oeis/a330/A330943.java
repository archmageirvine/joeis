package irvine.oeis.a330;

import irvine.oeis.MatulaBranchSequence;

/**
 * A330943 Matula-Goebel numbers of singleton-reduced rooted trees.
 * @author Gregory Morse
 */
public class A330943 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A330943() {
    super(v -> v.isLeaf() || v.children().stream().anyMatch(c -> c.outdegree() != 1));
  }
}
