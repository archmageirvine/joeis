package irvine.oeis.a137;

import irvine.oeis.PermutationPatternAvoidance;

/**
 * A137534 Number of permutations in S_n avoiding 352{bar 4}1 (i.e., every occurrence of 3521 is contained in an occurrence of a 35241).
 * occurrence of a 35241).
 * @author Gregory Morse
 */
public class A137534 extends PermutationPatternAvoidance {

  /** Construct the sequence. */
  public A137534() {
    super(0, "35241", 0, 8);
  }
}
