package irvine.oeis.a200;

import irvine.oeis.ModularWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200466
 * @author Gregory Morse
 */
public class A200466 extends ArraySelector {

  /** Construct the sequence. */
  public A200466() {
    super(1, new ModularWindowArray(4), 1, n -> new int[] {n, 5});
  }
}
