package irvine.oeis.a246;

import irvine.oeis.BinaryStepPatternOccurrences;

/**
 * A246229 Number of permutations of [n] with exactly nine (possibly overlapping) occurrences of the consecutive step pattern given by the binary expansion of n, where 1=up and 0=down.
 * @author Gregory Morse
 */
public class A246229 extends BinaryStepPatternOccurrences {

  /** Construct the sequence. */
  public A246229() {
    super(15, 9, false);
  }
}
