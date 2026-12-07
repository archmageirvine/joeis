package irvine.oeis.a399;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A399289 Number of permutations of [n] avoiding simultaneously consecutive patterns 1234 and 321.
 * @author Gregory Morse
 */
public class A399289 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A399289() {
    super(0, 0, "UUU", "DD");
  }
}
