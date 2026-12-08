package irvine.oeis.a137;

import irvine.oeis.PermutationPatternAvoidance;

/**
 * A137545 Number of permutations in S_n avoiding {bar 5}2143 (i.e., every occurrence of 2143 is contained in an occurrence of a 52143).
 * occurrence of a 52143).
 * @author Gregory Morse
 */
public class A137545 extends PermutationPatternAvoidance {

  /** Construct the sequence. */
  public A137545() {
    super(0, "52143", 0, 1);
  }
}
