package irvine.oeis.a294;

import irvine.oeis.FinitePermutationAvoidance;
import irvine.oeis.FiniteSequence;

/**
 * A294759 Number of permutations of [n] avoiding {4321, 1243, 1234}.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A294759 extends FiniteSequence {

  /** Construct the sequence. */
  public A294759() {
    super(FinitePermutationAvoidance.count("1243"));
  }
}
