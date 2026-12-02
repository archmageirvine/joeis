package irvine.oeis.a206;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206891 Number of 5Xn 0..1 arrays avoiding 0 1 0 horizontally and 1 0 0 vertically.
 * @author Gregory Morse
 */
public class A206891 extends ArraySelector {

  /** Construct the sequence. */
  public A206891() {
    super(1, new BinaryPatternArray(1, 1, 1, "010", "100"), 1, n -> new int[] {5, n});
  }
}
