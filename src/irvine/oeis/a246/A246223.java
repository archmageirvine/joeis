package irvine.oeis.a246;

import irvine.oeis.BinaryStepPatternOccurrences;

/**
 * A246223 Number of permutations of [n] with exactly three (possibly overlapping) occurrences of the consecutive step pattern given by the binary expansion of n, where 1=up and 0=down.
 * @author Gregory Morse
 */
public class A246223 extends BinaryStepPatternOccurrences {

  /** Construct the sequence. */
  public A246223() {
    super(7, 3, false);
  }
}
