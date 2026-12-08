package irvine.oeis.a137;

import irvine.oeis.PermutationPatternAvoidance;

/**
 * A137557 Number of permutations in S_n avoiding 345{bar 2}{bar 1} (i.e., every occurrence of 345 is contained in an occurrence of a 34521).
 * an occurrence of a 34521).
 * @author Gregory Morse
 */
public class A137557 extends PermutationPatternAvoidance {

  /** Construct the sequence. */
  public A137557() {
    super(0, "34521", 0, 24);
  }
}
