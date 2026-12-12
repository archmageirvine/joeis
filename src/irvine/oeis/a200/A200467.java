package irvine.oeis.a200;

import irvine.oeis.ModularWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200467
 * @author Gregory Morse
 */
public class A200467 extends ArraySelector {

  /** Construct the sequence. */
  public A200467() {
    super(1, new ModularWindowArray(4), 1, n -> new int[] {n, 6});
  }
}
