package irvine.oeis.a095;

import irvine.oeis.CyclicDifferenceSets;
import irvine.oeis.FiniteSequence;

/**
 * A095039 An example of a (v,k,lambda)=(40,13,4) cyclic difference set.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A095039 extends FiniteSequence {

  /** Construct the sequence. */
  public A095039() {
    super(1, FINITE, CyclicDifferenceSets.singer(3, 1, 7, 27, 1, 1, 0, 0));
  }
}
