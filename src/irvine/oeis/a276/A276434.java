package irvine.oeis.a276;

import irvine.oeis.MarkedPartMultiplicity;

/**
 * A276434 Sum over all partitions of n of the number of distinct parts i of multiplicity i+1.
 * @author Gregory Morse
 */
public class A276434 extends MarkedPartMultiplicity {

  /** Construct the sequence. */
  public A276434() {
    super(1, Mode.TOTAL);
  }
}
