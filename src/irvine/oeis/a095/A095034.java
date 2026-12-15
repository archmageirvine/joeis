package irvine.oeis.a095;

import irvine.oeis.CyclicDifferenceSets;
import irvine.oeis.FiniteSequence;

/**
 * A095034 An example of a (v,k,lambda)=(37,9,2) cyclic difference set.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A095034 extends FiniteSequence {

  /** Construct the sequence. */
  public A095034() {
    super(1, FINITE, CyclicDifferenceSets.residues(37, 4));
  }
}
