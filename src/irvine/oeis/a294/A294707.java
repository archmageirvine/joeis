package irvine.oeis.a294;

import irvine.oeis.FinitePermutationAvoidance;
import irvine.oeis.FiniteSequence;

/**
 * A294707 Number of permutations of [n] avoiding {4321, 3142, 1234}.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A294707 extends FiniteSequence {

  /** Construct the sequence. */
  public A294707() {
    super(FinitePermutationAvoidance.count("3142"));
  }
}
