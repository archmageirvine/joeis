package irvine.oeis.a092;

import irvine.oeis.ExtremalPartWeight;

/**
 * A092319 Sum of smallest parts of all partitions of n into odd distinct parts.
 * @author Gregory Morse
 */
public class A092319 extends ExtremalPartWeight {

  /** Construct the sequence. */
  public A092319() {
    super(1, Mode.MIN, true, true, false, true);
  }
}
