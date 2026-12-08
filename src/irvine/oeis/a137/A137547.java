package irvine.oeis.a137;

import irvine.oeis.PermutationPatternAvoidance;

/**
 * A137547 Number of permutations in S_n avoiding {bar 5}1243 (i.e., every occurrence of 1243 is contained in an occurrence of a 51243).
 * occurrence of a 51243).
 * @author Gregory Morse
 */
public class A137547 extends PermutationPatternAvoidance {

  /** Construct the sequence. */
  public A137547() {
    super(0, "51243", 0, 1);
  }
}
