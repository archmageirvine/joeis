package irvine.oeis.a095;

import irvine.oeis.CyclicDifferenceSets;
import irvine.oeis.FiniteSequence;

/**
 * A095036 An example of a (v,k,lambda)=(91,10,1) cyclic difference set.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A095036 extends FiniteSequence {

  /** Construct the sequence. */
  public A095036() {
    super(1, FINITE, CyclicDifferenceSets.singer(3, 2, 16, 0, 1, 1, 0, 0, 0, 0));
  }
}
