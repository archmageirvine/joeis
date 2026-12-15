package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204653
 * @author Gregory Morse
 */
public class A204653 extends ArraySelector {

  /** Construct the sequence. */
  public A204653() {
    super(1, new MonochromaticLineArray(4, true, 1, 8), 1, n -> new int[] {n, 2});
  }
}
