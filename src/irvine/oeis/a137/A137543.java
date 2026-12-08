package irvine.oeis.a137;

import irvine.oeis.PermutationPatternAvoidance;

/**
 * A137543 Number of permutations in S_n avoiding {bar 1}3245 (i.e., every occurrence of 3245 is contained in an occurrence of a 13245).
 * occurrence of a 13245).
 * @author Gregory Morse
 */
public class A137543 extends PermutationPatternAvoidance {

  /** Construct the sequence. */
  public A137543() {
    super(0, "13245", 0, 1);
  }
}
