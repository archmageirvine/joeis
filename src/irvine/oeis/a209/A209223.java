package irvine.oeis.a209;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209223 Number of n X 7 0..1 arrays avoiding 0 0 0 and 0 1 0 horizontally and 0 1 0 and 1 1 1 vertically.
 * @author Gregory Morse
 */
public class A209223 extends ArraySelector {

  /** Construct the sequence. */
  public A209223() {
    super(1, new BinaryPatternArray(1, 1, 1, "000 010", "010 111"), 1, n -> new int[] {n, 7});
  }
}
