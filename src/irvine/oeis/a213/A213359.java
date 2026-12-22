package irvine.oeis.a213;

import irvine.oeis.ExtremalPartWeight;

/**
 * A213359 Sum of all parts that are not the smallest part (counted with multiplicity) of all partitions of n.
 * @author Gregory Morse
 */
public class A213359 extends ExtremalPartWeight {

  /** Construct the sequence. */
  public A213359() {
    super(1, Mode.EXCLUDE_MIN, false, false, true, true);
  }
}
