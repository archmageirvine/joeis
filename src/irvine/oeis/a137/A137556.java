package irvine.oeis.a137;

import irvine.oeis.PermutationPatternAvoidance;

/**
 * A137556 Number of permutations in S_n avoiding {bar 1}432{bar 5} (i.e., every occurrence of 432 is contained in an occurrence of a 14325).
 * an occurrence of a 14325).
 * @author Gregory Morse
 */
public class A137556 extends PermutationPatternAvoidance {

  /** Construct the sequence. */
  public A137556() {
    super(0, "14325", 0, 17);
  }
}
