package irvine.oeis.a092;

import irvine.oeis.ExtremalPartWeight;

/**
 * A092313 Sum of smallest parts (counted with multiplicity) of all partitions of n into odd parts.
 * @author Gregory Morse
 */
public class A092313 extends ExtremalPartWeight {

  /** Construct the sequence. */
  public A092313() {
    super(1, Mode.MIN, true, false, true, true);
  }
}
