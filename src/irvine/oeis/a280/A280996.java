package irvine.oeis.a280;

import irvine.oeis.MatulaBranchSequence;

/**
 * A280996 Prime Matula-Goebel numbers of generalized Bethe trees.
 * @author Gregory Morse
 */
public class A280996 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A280996() {
    super(t -> t.root().outdegree() == 1, v -> branches(v).distinct().count() <= 1);
  }
}
