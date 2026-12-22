package irvine.oeis.a092;

import irvine.oeis.ExtremalPartWeight;

/**
 * A092321 Sum of largest parts (counted with multiplicity) of all partitions of n.
 * @author Gregory Morse
 */
public class A092321 extends ExtremalPartWeight {

  /** Construct the sequence. */
  public A092321() {
    super(0, Mode.MAX, false, false, true, true);
  }
}
