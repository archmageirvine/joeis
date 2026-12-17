package irvine.oeis.a294;

import irvine.oeis.FinitePermutationAvoidance;
import irvine.oeis.FiniteSequence;

/**
 * A294760 Number of permutations of [n] avoiding {4321, 1324, 1234}.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A294760 extends FiniteSequence {

  /** Construct the sequence. */
  public A294760() {
    super(FinitePermutationAvoidance.count("1324"));
  }
}
