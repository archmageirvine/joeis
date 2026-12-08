package irvine.oeis.a137;

import irvine.oeis.PermutationPatternAvoidance;

/**
 * A137548 Number of permutations in S_n avoiding {bar 5}1234 (i.e., every occurrence of 1234 is contained in an occurrence of a 51234).
 * occurrence of a 51234).
 * @author Gregory Morse
 */
public class A137548 extends PermutationPatternAvoidance {

  /** Construct the sequence. */
  public A137548() {
    super(0, "51234", 0, 1);
  }
}
