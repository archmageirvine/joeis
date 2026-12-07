package irvine.oeis.a200;

import irvine.oeis.PermutationPatternAvoidance;

/**
 * A200405 Number of permutations of [n] avoiding the pattern 214-3.
 * @author Gregory Morse
 */
public class A200405 extends PermutationPatternAvoidance {

  /** Construct the sequence. */
  public A200405() {
    super(1, "2143", 3, 0);
  }
}
