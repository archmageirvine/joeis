package irvine.oeis.a205;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205269
 * @author Gregory Morse
 */
public class A205269 extends ArraySelector {

  /** Construct the sequence. */
  public A205269() {
    super(1, new MonochromaticLineArray(2, false, 1, 7), 1, n -> new int[] {n, 4});
  }
}
