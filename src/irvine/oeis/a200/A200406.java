package irvine.oeis.a200;

import irvine.oeis.PermutationPatternAvoidance;

/**
 * A200406 Number of permutations of [n] avoiding the pattern 12-3-4.
 * @author Gregory Morse
 */
public class A200406 extends PermutationPatternAvoidance {

  /** Construct the sequence. */
  public A200406() {
    super(1, "1234", 1, 0);
  }
}
