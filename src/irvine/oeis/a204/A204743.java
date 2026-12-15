package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204743
 * @author Gregory Morse
 */
public class A204743 extends ArraySelector {

  /** Construct the sequence. */
  public A204743() {
    super(1, new MonochromaticLineArray(3, true, 1, 1), 1, n -> new int[] {n, 3});
  }
}
