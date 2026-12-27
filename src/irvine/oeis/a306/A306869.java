package irvine.oeis.a306;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A306869 Lexicographically earliest sequence of distinct positive terms such that the binary representation of the bitwise-OR of two consecutive terms has exactly one run of consecutive ones.
 * @author Gregory Morse
 */
public class A306869 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A306869() {
    super(1, 1, 1, Rule.OR_RUN_ONES);
  }
}
