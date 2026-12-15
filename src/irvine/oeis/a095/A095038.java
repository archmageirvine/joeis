package irvine.oeis.a095;

import irvine.oeis.CyclicDifferenceSets;
import irvine.oeis.FiniteSequence;

/**
 * A095038 An example of a (v,k,lambda)=(133,12,1) cyclic difference set.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A095038 extends FiniteSequence {

  /** Construct the sequence. */
  public A095038() {
    super(1, FINITE, CyclicDifferenceSets.singer(11, 1, 1, 10, 7, 1, 0));
  }
}
