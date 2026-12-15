package irvine.oeis.a095;

import irvine.oeis.CyclicDifferenceSets;
import irvine.oeis.FiniteSequence;

/**
 * A095045 An example of a (v,k,lambda)=(307,18,1) cyclic difference set.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A095045 extends FiniteSequence {

  /** Construct the sequence. */
  public A095045() {
    super(1, FINITE, CyclicDifferenceSets.singer(17, 1, 106, 299, 3, 1, 0));
  }
}
