package irvine.oeis.a137;

import irvine.oeis.PermutationPatternAvoidance;

/**
 * A137541 Number of permutations in S_n avoiding 1{bar 5}234 (i.e., every occurrence of 1234 is contained in an occurrence of a 15234).
 * occurrence of a 15234).
 * @author Gregory Morse
 */
public class A137541 extends PermutationPatternAvoidance {

  /** Construct the sequence. */
  public A137541() {
    super(0, "15234", 0, 2);
  }
}
