package irvine.oeis.a276;

import irvine.oeis.MarkedPartMultiplicity;

/**
 * A276428 Sum over all partitions of n of the number of distinct parts i of multiplicity i.
 * @author Gregory Morse
 */
public class A276428 extends MarkedPartMultiplicity {

  /** Construct the sequence. */
  public A276428() {
    super(0, Mode.TOTAL);
  }
}
