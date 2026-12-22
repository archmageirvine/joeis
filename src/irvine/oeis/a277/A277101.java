package irvine.oeis.a277;

import irvine.oeis.MarkedPartMultiplicity;

/**
 * A277101 Sum over all partitions of n of the number of distinct parts i of multiplicity i - 1.
 * @author Gregory Morse
 */
public class A277101 extends MarkedPartMultiplicity {

  /** Construct the sequence. */
  public A277101() {
    super(-1, Mode.TOTAL);
  }
}
