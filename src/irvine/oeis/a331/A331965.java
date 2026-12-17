package irvine.oeis.a331;

import irvine.oeis.MatulaBranchSequence;

/**
 * A331965 Matula-Goebel numbers of lone-child-avoiding rooted semi-identity trees.
 * @author Gregory Morse
 */
public class A331965 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A331965() {
    super(v -> v.outdegree() != 1 && semiIdentity(v));
  }
}
