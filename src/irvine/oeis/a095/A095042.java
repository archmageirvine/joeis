package irvine.oeis.a095;

import irvine.oeis.CyclicDifferenceSets;
import irvine.oeis.FiniteSequence;

/**
 * A095042 One of two (v,k,lambda)=(31,15,7) cyclic difference sets. The other one is A095041.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A095042 extends FiniteSequence {

  /** Construct the sequence. */
  public A095042() {
    super(1, FINITE, CyclicDifferenceSets.residues(31, 2));
  }
}
