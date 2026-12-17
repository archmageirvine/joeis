package irvine.oeis.a318;

import irvine.oeis.MatulaBranchSequence;

/**
 * A318692 Matula-Goebel numbers of series-reduced powerful uniform rooted trees.
 * @author Gregory Morse
 */
public class A318692 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A318692() {
    super(v -> uniformPower(v));
  }
}
