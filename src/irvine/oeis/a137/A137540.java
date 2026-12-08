package irvine.oeis.a137;

import irvine.oeis.PermutationPatternAvoidance;

/**
 * A137540 Number of permutations in S_n avoiding {bar 4}1253 (i.e., every occurrence of 1253 is contained in an occurrence of a 41253).
 * occurrence of a 41253).
 * @author Gregory Morse
 */
public class A137540 extends PermutationPatternAvoidance {

  /** Construct the sequence. */
  public A137540() {
    super(0, "41253", 0, 1);
  }
}
