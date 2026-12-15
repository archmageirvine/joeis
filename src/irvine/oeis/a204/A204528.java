package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204528
 * @author Gregory Morse
 */
public class A204528 extends ArraySelector {

  /** Construct the sequence. */
  public A204528() {
    super(1, new MonochromaticLineArray(4, false, 1, 7), 1, n -> new int[] {n, 3});
  }
}
