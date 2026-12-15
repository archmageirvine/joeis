package irvine.oeis.a095;

import irvine.oeis.CyclicDifferenceSets;
import irvine.oeis.FiniteSequence;

/**
 * A095030 An example of a (v,k,lambda)=(31,6,1) cyclic difference set.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A095030 extends FiniteSequence {

  /** Construct the sequence. */
  public A095030() {
    super(1, FINITE, CyclicDifferenceSets.singer(5, 1, 1, 24, 2, 1, 0));
  }
}
