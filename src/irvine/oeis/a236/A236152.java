package irvine.oeis.a236;

import irvine.oeis.PaletteBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236152 Number of (n+1) X (5+1) 0..2 arrays colored with the sets of distinct values in every 2 X 2 subblock.
 * @author Gregory Morse
 */
public class A236152 extends ArraySelector {

  /** Construct the sequence. */
  public A236152() {
    super(1, new PaletteBlockColorArray(3, false), 1, 1, n -> new int[] {n, 5}, true);
  }
}
