package irvine.oeis.a207;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207224 Number of nX4 0..2 arrays avoiding the patterns z z+1 z or z z-1 z in any row, column or nw-se diagonal.
 * @author Gregory Morse
 */
public class A207224 extends ArraySelector {

  /** Construct the sequence. */
  public A207224() {
    super(1, new TranslatedPatternArray(1, 1, 1, 3, "DHV", new int[] {-1, 0}, new int[] {1, 0}), 1, n -> new int[] {n, 4});
  }
}
