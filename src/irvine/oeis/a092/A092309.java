package irvine.oeis.a092;

import irvine.oeis.ExtremalPartWeight;

/**
 * A092309 Sum of smallest parts (counted with multiplicity) of all partitions of n.
 * @author Gregory Morse
 */
public class A092309 extends ExtremalPartWeight {

  /** Construct the sequence. */
  public A092309() {
    super(1, Mode.MIN, false, false, true, true);
  }
}
