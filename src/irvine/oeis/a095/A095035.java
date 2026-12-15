package irvine.oeis.a095;

import irvine.oeis.CyclicDifferenceSets;
import irvine.oeis.FiniteSequence;

/**
 * A095035 An example of a (v,k,lambda)=(73,9,1) cyclic difference set.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A095035 extends FiniteSequence {

  /** Construct the sequence. */
  public A095035() {
    super(1, FINITE, CyclicDifferenceSets.singer(2, 3, 3, 26, 1, 0, 0, 1, 1, 0, 1, 0, 0));
  }
}
