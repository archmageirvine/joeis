package irvine.oeis.a206;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206651
 * @author Gregory Morse
 */
public class A206651 extends ArraySelector {

  /** Construct the sequence. */
  public A206651() {
    super(1, new MonochromaticLineArray(2, false, 2, 2), 1, n -> new int[] {n, n});
  }
}
