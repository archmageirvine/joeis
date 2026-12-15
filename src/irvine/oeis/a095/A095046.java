package irvine.oeis.a095;

import irvine.oeis.CyclicDifferenceSets;
import irvine.oeis.FiniteSequence;

/**
 * A095046 An example of a (v,k,lambda)=(381,20,1) cyclic difference set.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A095046 extends FiniteSequence {

  /** Construct the sequence. */
  public A095046() {
    super(1, FINITE, CyclicDifferenceSets.singer(19, 1, 26, 176, 15, 1, 0));
  }
}
