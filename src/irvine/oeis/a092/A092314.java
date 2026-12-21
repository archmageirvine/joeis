package irvine.oeis.a092;

import irvine.oeis.ExtremalPartWeight;

/**
 * A092314 Sum of smallest parts of all partitions of n into odd parts.
 * @author Gregory Morse
 */
public class A092314 extends ExtremalPartWeight {

  /** Construct the sequence. */
  public A092314() {
    super(1, Mode.MIN, true, false, false, true);
  }
}
