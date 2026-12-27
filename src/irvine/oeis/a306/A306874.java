package irvine.oeis.a306;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A306874 Lexicographically earliest sequence of distinct positive terms such that the binary representation of the bitwise-OR of two consecutive terms has exactly one run of consecutive zeros.
 * @author Gregory Morse
 */
public class A306874 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A306874() {
    super(1, 1, 1, Rule.OR_RUN_ZEROS);
  }
}
