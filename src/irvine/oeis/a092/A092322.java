package irvine.oeis.a092;

import irvine.oeis.ExtremalPartWeight;

/**
 * A092322 Sum of largest parts of all partitions of n into odd parts.
 * @author Gregory Morse
 */
public class A092322 extends ExtremalPartWeight {

  /** Construct the sequence. */
  public A092322() {
    super(1, Mode.MAX, true, false, false, true);
  }
}
