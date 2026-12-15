package irvine.oeis.a095;

import irvine.oeis.CyclicDifferenceSets;
import irvine.oeis.FiniteSequence;

/**
 * A095033 An example of a (v,k,lambda)=(19,9,4) cyclic difference set.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A095033 extends FiniteSequence {

  /** Construct the sequence. */
  public A095033() {
    super(1, FINITE, CyclicDifferenceSets.residues(19, 2));
  }
}
