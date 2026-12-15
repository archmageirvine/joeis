package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204859
 * @author Gregory Morse
 */
public class A204859 extends ArraySelector {

  /** Construct the sequence. */
  public A204859() {
    super(1, new MonochromaticLineArray(2, true, 2, 2), 1, n -> new int[] {n, n});
  }
}
