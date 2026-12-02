package irvine.oeis.a206;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206998 Number of nX6 0..1 arrays avoiding 0 1 0 horizontally and 0 1 1 vertically.
 * @author Gregory Morse
 */
public class A206998 extends ArraySelector {

  /** Construct the sequence. */
  public A206998() {
    super(1, new BinaryPatternArray(1, 1, 1, "010", "011"), 1, n -> new int[] {n, 6});
  }
}
