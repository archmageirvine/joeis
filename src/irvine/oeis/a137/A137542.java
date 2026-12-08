package irvine.oeis.a137;

import irvine.oeis.PermutationPatternAvoidance;

/**
 * A137542 Number of permutations in S_n avoiding {bar 1}3425 (i.e., every occurrence of 3425 is contained in an occurrence of a 13425).
 * occurrence of a 13425).
 * @author Gregory Morse
 */
public class A137542 extends PermutationPatternAvoidance {

  /** Construct the sequence. */
  public A137542() {
    super(0, "13425", 0, 1);
  }
}
