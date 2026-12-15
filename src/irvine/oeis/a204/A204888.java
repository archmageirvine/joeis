package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204888
 * @author Gregory Morse
 */
public class A204888 extends ArraySelector {

  /** Construct the sequence. */
  public A204888() {
    super(1, new MonochromaticLineArray(3, false, 1, 7), 1, n -> new int[] {n, 4});
  }
}
