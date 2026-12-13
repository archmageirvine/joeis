package irvine.oeis.a207;

import irvine.oeis.ModularWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207099 Number of 0..7 arrays x(0..n-1) of n elements with each no smaller than the sum of its two previous neighbors modulo 8.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A207099 extends ArraySelector {

  /** Construct the sequence. */
  public A207099() {
    super(1, new ModularWindowArray(2), 1, n -> new int[] {n, 7});
  }
}
