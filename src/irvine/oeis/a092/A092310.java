package irvine.oeis.a092;

import irvine.oeis.ExtremalPartWeight;

/**
 * A092310 Sum of largest parts (counted with multiplicity) of all partitions of n into odd parts.
 * @author Gregory Morse
 */
public class A092310 extends ExtremalPartWeight {

  /** Construct the sequence. */
  public A092310() {
    super(1, Mode.MAX, true, false, true, true);
  }
}
