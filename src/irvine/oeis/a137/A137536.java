package irvine.oeis.a137;

import irvine.oeis.PermutationPatternAvoidance;

/**
 * A137536 Number of permutations in S_n avoiding {bar 4}2153 (i.e., every occurrence of 2153 is contained in an occurrence of a 42153).
 * occurrence of a 42153).
 * @author Gregory Morse
 */
public class A137536 extends PermutationPatternAvoidance {

  /** Construct the sequence. */
  public A137536() {
    super(0, "42153", 0, 1);
  }
}
