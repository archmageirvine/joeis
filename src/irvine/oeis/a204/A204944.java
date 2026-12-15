package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204944
 * @author Gregory Morse
 */
public class A204944 extends ArraySelector {

  /** Construct the sequence. */
  public A204944() {
    super(1, new MonochromaticLineArray(3, false, 1, 1), 1, n -> new int[] {n, 4});
  }
}
