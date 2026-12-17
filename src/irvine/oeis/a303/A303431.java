package irvine.oeis.a303;

import irvine.oeis.MatulaBranchSequence;

/**
 * A303431 Aperiodic tree numbers. Matula-Goebel numbers of aperiodic rooted trees.
 * @author Gregory Morse
 */
public class A303431 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A303431() {
    super(v -> aperiodic(v));
  }
}
