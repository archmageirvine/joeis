package irvine.oeis.a095;

import irvine.oeis.CyclicDifferenceSets;
import irvine.oeis.FiniteSequence;

/**
 * A095032 An example of a (v,k,lambda)=(57,8,1) cyclic difference set.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A095032 extends FiniteSequence {

  /** Construct the sequence. */
  public A095032() {
    super(1, FINITE, CyclicDifferenceSets.singer(7, 1, 8, 55, 5, 1, 0));
  }
}
