package irvine.oeis.a207;

import irvine.oeis.ModularWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207097
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A207097 extends ArraySelector {

  /** Construct the sequence. */
  public A207097() {
    super(1, new ModularWindowArray(2), 1, n -> new int[] {n, 5});
  }
}
