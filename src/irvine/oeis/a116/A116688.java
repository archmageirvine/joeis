package irvine.oeis.a116;

import irvine.oeis.ExtremalPartWeight;

/**
 * A116688 Sum over all partitions of n of the sum of the parts that are smaller than the largest part.
 * @author Gregory Morse
 */
public class A116688 extends ExtremalPartWeight {

  /** Construct the sequence. */
  public A116688() {
    super(1, Mode.EXCLUDE_MAX, false, false, true, true);
  }
}
