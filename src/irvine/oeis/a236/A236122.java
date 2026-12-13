package irvine.oeis.a236;

import irvine.oeis.PaletteBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236122 Number of (n+1)X(3+1) 0..3 arrays colored with the sets of distinct values in every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236122 extends ArraySelector {

  /** Construct the sequence. */
  public A236122() {
    super(1, new PaletteBlockColorArray(4, false), 1, 1, n -> new int[] {n, 3}, true);
  }
}
