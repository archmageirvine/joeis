package irvine.oeis.a276;

import irvine.oeis.MarkedPartMultiplicity;

/**
 * A276433 Irregular triangle read by rows: T(n,k) is the number of partitions of n having k distinct parts i of multiplicity i+1 (n&gt;=0).
 * @author Gregory Morse
 */
public class A276433 extends MarkedPartMultiplicity {

  /** Construct the sequence. */
  public A276433() {
    super(1, Mode.ROWS);
  }
}
