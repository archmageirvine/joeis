package irvine.oeis.a294;

import irvine.oeis.FinitePermutationAvoidance;
import irvine.oeis.FiniteSequence;

/**
 * A294706 Number of permutations of [n] avoiding {4321, 3412, 1234}.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A294706 extends FiniteSequence {

  /** Construct the sequence. */
  public A294706() {
    super(FinitePermutationAvoidance.count("3412"));
  }
}
