package irvine.oeis.a249;

import irvine.oeis.BinaryStepPatternOccurrences;

/**
 * A249249 Total number of occurrences of the consecutive step pattern given by the binary expansion of n (where 1=up and 0=down) in all permutations of [n].
 * @author Gregory Morse
 */
public class A249249 extends BinaryStepPatternOccurrences {

  /** Construct the sequence. */
  public A249249() {
    super(0, -1, false);
  }
}
