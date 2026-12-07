package irvine.oeis.a246;

import irvine.oeis.BinaryStepPatternOccurrences;

/**
 * A246227 Number of permutations of [n] with exactly seven (possibly overlapping) occurrences of the consecutive step pattern given by the binary expansion of n, where 1=up and 0=down.
 * @author Gregory Morse
 */
public class A246227 extends BinaryStepPatternOccurrences {

  /** Construct the sequence. */
  public A246227() {
    super(15, 7, false);
  }
}
