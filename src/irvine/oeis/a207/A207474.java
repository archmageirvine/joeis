package irvine.oeis.a207;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207474 Number of nX3 0..3 arrays avoiding the patterns z z+1 z or z z-1 z in any row, column or nw-se diagonal.
 * @author Gregory Morse
 */
public class A207474 extends ArraySelector {

  /** Construct the sequence. */
  public A207474() {
    super(1, new TranslatedPatternArray(1, 1, 1, 4, "DHV", new int[] {-1, 0}, new int[] {1, 0}), 1, n -> new int[] {n, 3});
  }
}
