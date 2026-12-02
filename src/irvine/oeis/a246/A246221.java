package irvine.oeis.a246;

import irvine.oeis.BinaryStepPatternOccurrences;

/**
 * A246221 Number of permutations of [n] with exactly one occurrence of the consecutive step pattern given by the binary expansion of n, where 1=up and 0=down.
 * @author Gregory Morse
 */
public class A246221 extends BinaryStepPatternOccurrences {

  /** Construct the sequence. */
  public A246221() {
    super(3, 1, false);
  }
}
