package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204317
 * @author Gregory Morse
 */
public class A204317 extends ArraySelector {

  /** Construct the sequence. */
  public A204317() {
    super(1, new MonochromaticLineArray(4, true, 2, 8), 1, n -> new int[] {n, 2});
  }
}
