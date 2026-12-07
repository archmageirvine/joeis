package irvine.oeis.a200;

import irvine.oeis.PermutationPatternAvoidance;

/**
 * A200403 Number of permutations of [n] avoiding the pattern 124-3.
 * @author Gregory Morse
 */
public class A200403 extends PermutationPatternAvoidance {

  /** Construct the sequence. */
  public A200403() {
    super(1, "1243", 3, 0);
  }
}
