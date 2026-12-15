package irvine.oeis.a095;

import irvine.oeis.CyclicDifferenceSets;
import irvine.oeis.FiniteSequence;

/**
 * A095040 An example of a (v,k,lambda)=(183,14,1) cyclic difference set.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A095040 extends FiniteSequence {

  /** Construct the sequence. */
  public A095040() {
    super(1, FINITE, CyclicDifferenceSets.singer(13, 1, 20, 1, 6, 2, 0));
  }
}
