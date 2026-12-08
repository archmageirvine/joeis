package irvine.oeis.a137;

import irvine.oeis.PermutationPatternAvoidance;

/**
 * A137537 Number of permutations in S_n avoiding 5134{bar 2} (i.e., every occurrence of 5134 is contained in an occurrence of a 51342).
 * occurrence of a 51342).
 * @author Gregory Morse
 */
public class A137537 extends PermutationPatternAvoidance {

  /** Construct the sequence. */
  public A137537() {
    super(0, "51342", 0, 16);
  }
}
