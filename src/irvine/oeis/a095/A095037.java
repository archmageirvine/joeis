package irvine.oeis.a095;

import irvine.oeis.CyclicDifferenceSets;
import irvine.oeis.FiniteSequence;

/**
 * A095037 An example of a (v,k,lambda)=(23,11,5) cyclic difference set.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A095037 extends FiniteSequence {

  /** Construct the sequence. */
  public A095037() {
    super(1, FINITE, CyclicDifferenceSets.residues(23, 2));
  }
}
