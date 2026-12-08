package irvine.oeis.a137;

import irvine.oeis.PermutationPatternAvoidance;

/**
 * A137544 Number of permutations in S_n avoiding {bar 5}1342 (i.e., every occurrence of 1342 is contained in an occurrence of a 51342).
 * occurrence of a 51342).
 * @author Gregory Morse
 */
public class A137544 extends PermutationPatternAvoidance {

  /** Construct the sequence. */
  public A137544() {
    super(0, "51342", 0, 1);
  }
}
