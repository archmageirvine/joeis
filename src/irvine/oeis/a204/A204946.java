package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204946
 * @author Gregory Morse
 */
public class A204946 extends ArraySelector {

  /** Construct the sequence. */
  public A204946() {
    super(1, new MonochromaticLineArray(3, true, 2, 2), 1, n -> new int[] {n, n});
  }
}
