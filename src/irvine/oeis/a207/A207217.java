package irvine.oeis.a207;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207217 Number of nX4 0..2 arrays avoiding the pattern z z+1 z in any row or column.
 * @author Gregory Morse
 */
public class A207217 extends ArraySelector {

  /** Construct the sequence. */
  public A207217() {
    super(1, new TranslatedPatternArray(1, 1, 1, 3, "HV", new int[] {1, 0}), 1, n -> new int[] {n, 4});
  }
}
