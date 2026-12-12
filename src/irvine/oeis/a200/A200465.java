package irvine.oeis.a200;

import irvine.oeis.ModularWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200465
 * @author Gregory Morse
 */
public class A200465 extends ArraySelector {

  /** Construct the sequence. */
  public A200465() {
    super(1, new ModularWindowArray(4), 1, n -> new int[] {n, 4});
  }
}
