package irvine.oeis.a390;

import irvine.oeis.base.BinaryIndexSubsets;

/**
 * A390091 Numbers whose binary indices have distinct first differences.
 * @author Gregory Morse
 */
public class A390091 extends BinaryIndexSubsets {

  /** Construct the sequence. */
  public A390091() {
    super(1, Type.DISTINCT_GAPS, true);
  }
}
