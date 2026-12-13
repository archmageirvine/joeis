package irvine.oeis.a200;

import irvine.oeis.ModularWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200664
 * @author Gregory Morse
 */
public class A200664 extends ArraySelector {

  /** Construct the sequence. */
  public A200664() {
    super(1, new ModularWindowArray(3), 1, n -> new int[] {n, 4});
  }
}
