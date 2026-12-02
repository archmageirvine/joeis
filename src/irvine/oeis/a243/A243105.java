package irvine.oeis.a243;

import irvine.oeis.BinaryStepPatternOccurrences;

/**
 * A243105 Number of permutations of [n] with exactly ten (possibly overlapping) occurrences of the consecutive step pattern given by the binary expansion of n, where 1=up and 0=down.
 * @author Gregory Morse
 */
public class A243105 extends BinaryStepPatternOccurrences {

  /** Construct the sequence. */
  public A243105() {
    super(15, 10, false);
  }
}
