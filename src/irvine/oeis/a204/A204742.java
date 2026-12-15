package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204742
 * @author Gregory Morse
 */
public class A204742 extends ArraySelector {

  /** Construct the sequence. */
  public A204742() {
    super(1, new MonochromaticLineArray(3, true, 1, 1), 1, n -> new int[] {n, 2});
  }
}
