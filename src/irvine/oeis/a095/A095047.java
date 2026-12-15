package irvine.oeis.a095;

import irvine.oeis.CyclicDifferenceSets;
import irvine.oeis.FiniteSequence;

/**
 * A095047 An example of a (v,k,lambda)=(107,53,26) cyclic difference set.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A095047 extends FiniteSequence {

  /** Construct the sequence. */
  public A095047() {
    super(1, FINITE, CyclicDifferenceSets.residues(107, 2));
  }
}
