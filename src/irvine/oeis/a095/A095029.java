package irvine.oeis.a095;

import irvine.oeis.CyclicDifferenceSets;
import irvine.oeis.FiniteSequence;

/**
 * A095029 An example of a (v,k,lambda)=(21,5,1) cyclic difference set.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A095029 extends FiniteSequence {

  /** Construct the sequence. */
  public A095029() {
    super(1, FINITE, CyclicDifferenceSets.singer(2, 2, 5, 7, 1, 1, 0, 1, 1, 0));
  }
}
