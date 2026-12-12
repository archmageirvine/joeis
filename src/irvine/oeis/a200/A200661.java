package irvine.oeis.a200;

import irvine.oeis.ModularWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200661
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200661 extends ArraySelector {

  /** Construct the sequence. */
  public A200661() {
    super(1, new ModularWindowArray(3), 1, n -> new int[] {n, 1});
  }
}
