package irvine.oeis.a294;

import irvine.oeis.FinitePermutationAvoidance;
import irvine.oeis.FiniteSequence;

/**
 * A294754 Number of permutations of [n] avoiding {4321, 4123, 1234}.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A294754 extends FiniteSequence {

  /** Construct the sequence. */
  public A294754() {
    super(FinitePermutationAvoidance.count("4123"));
  }
}
