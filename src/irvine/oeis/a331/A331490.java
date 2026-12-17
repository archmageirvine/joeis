package irvine.oeis.a331;

import irvine.oeis.MatulaBranchSequence;

/**
 * A331490 Matula-Goebel numbers of series-reduced rooted trees with more than two branches (of the root).
 * @author Gregory Morse
 */
public class A331490 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A331490() {
    super(t -> t.root().outdegree() > 2, v -> v.outdegree() != 1);
  }
}
