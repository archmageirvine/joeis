package irvine.oeis.a137;

import irvine.oeis.PermutationPatternAvoidance;

/**
 * A137555 Number of permutations in S_n avoiding {bar 4}{bar 5}123 (i.e., every occurrence of 123 is contained in an occurrence of a 45123).
 * an occurrence of a 45123).
 * @author Gregory Morse
 */
public class A137555 extends PermutationPatternAvoidance {

  /** Construct the sequence. */
  public A137555() {
    super(0, "45123", 0, 3);
  }
}
