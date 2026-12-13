package irvine.oeis.a207;

import irvine.oeis.ModularWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207098 Number of 0..6 arrays x(0..n-1) of n elements with each no smaller than the sum of its two previous neighbors modulo 7.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A207098 extends ArraySelector {

  /** Construct the sequence. */
  public A207098() {
    super(1, new ModularWindowArray(2), 1, n -> new int[] {n, 6});
  }
}
