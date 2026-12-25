package irvine.oeis.a390;

import irvine.oeis.base.BinaryIndexSubsets;

/**
 * A390305 Numbers &gt; 0 whose binary indices have strictly increasing first differences.
 * @author Gregory Morse
 */
public class A390305 extends BinaryIndexSubsets {

  /** Construct the sequence. */
  public A390305() {
    super(1, Type.INCREASING_GAPS, false);
  }
}
