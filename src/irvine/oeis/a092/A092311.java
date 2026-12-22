package irvine.oeis.a092;

import irvine.oeis.ExtremalPartWeight;

/**
 * A092311 Total number of largest parts in all partitions of n into odd parts.
 * @author Gregory Morse
 */
public class A092311 extends ExtremalPartWeight {

  /** Construct the sequence. */
  public A092311() {
    super(1, Mode.MAX, true, false, true, false);
  }
}
