package irvine.oeis.a294;

import irvine.oeis.FinitePermutationAvoidance;
import irvine.oeis.FiniteSequence;

/**
 * A294753 Number of permutations of [n] avoiding {4321, 1423, 1234}.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A294753 extends FiniteSequence {

  /** Construct the sequence. */
  public A294753() {
    super(FinitePermutationAvoidance.count("1423"));
  }
}
