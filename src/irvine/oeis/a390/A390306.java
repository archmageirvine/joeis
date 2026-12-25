package irvine.oeis.a390;

import irvine.oeis.base.BinaryIndexSubsets;

/**
 * A390306 Numbers &gt; 0 whose binary indices have strictly decreasing first differences.
 * @author Gregory Morse
 */
public class A390306 extends BinaryIndexSubsets {

  /** Construct the sequence. */
  public A390306() {
    super(1, Type.DECREASING_GAPS, false);
  }
}
