package irvine.oeis.a095;

import irvine.oeis.CyclicDifferenceSets;
import irvine.oeis.FiniteSequence;

/**
 * A095044 An example of a (v,k,lambda)=(273,17,1) cyclic difference set.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A095044 extends FiniteSequence {

  /** Construct the sequence. */
  public A095044() {
    super(1, FINITE, CyclicDifferenceSets.singer(2, 4, 11, 0, 1, 0, 0, 0, 0, 1, 1, 0, 1, 0, 0, 0));
  }
}
