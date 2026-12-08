package irvine.oeis.a137;

import irvine.oeis.PermutationPatternAvoidance;

/**
 * A137539 Number of permutations in S_n avoiding 1{bar 5}324 (i.e., every occurrence of 1324 is contained in an occurrence of a 15324).
 * occurrence of a 15324).
 * @author Gregory Morse
 */
public class A137539 extends PermutationPatternAvoidance {

  /** Construct the sequence. */
  public A137539() {
    super(0, "15324", 0, 2);
  }
}
