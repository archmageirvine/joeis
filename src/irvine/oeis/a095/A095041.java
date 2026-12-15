package irvine.oeis.a095;

import irvine.oeis.CyclicDifferenceSets;
import irvine.oeis.FiniteSequence;

/**
 * A095041 One of two (v,k,lambda)=(31,15,7) cyclic difference sets. The other one is A095042.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A095041 extends FiniteSequence {

  /** Construct the sequence. */
  public A095041() {
    super(1, FINITE, CyclicDifferenceSets.singer(2, 1, 15, 2, 1, 0, 1, 0, 0));
  }
}
