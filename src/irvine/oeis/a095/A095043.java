package irvine.oeis.a095;

import irvine.oeis.CyclicDifferenceSets;
import irvine.oeis.FiniteSequence;

/**
 * A095043 An example of a (v,k,lambda)=(35,17,8) cyclic difference set.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A095043 extends FiniteSequence {

  /** Construct the sequence. */
  public A095043() {
    super(1, FINITE, CyclicDifferenceSets.twinPrime(5));
  }
}
