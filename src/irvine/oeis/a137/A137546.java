package irvine.oeis.a137;

import irvine.oeis.PermutationPatternAvoidance;

/**
 * A137546 Number of permutations in S_n avoiding 5234{bar 1} (i.e., every occurrence of 5234 is contained in an occurrence of a 52341).
 * occurrence of a 52341).
 * @author Gregory Morse
 */
public class A137546 extends PermutationPatternAvoidance {

  /** Construct the sequence. */
  public A137546() {
    super(0, "52341", 0, 16);
  }
}
