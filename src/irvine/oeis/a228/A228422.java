package irvine.oeis.a228;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A228422 Number of permutations of [n] with exactly two (possibly overlapping) occurrences of some of the consecutive patterns 123, 1432, 2431, 3421.
 * @author Gregory Morse
 */
public class A228422 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A228422() {
    super(0, 2, "UU", "UDD");
  }
}
