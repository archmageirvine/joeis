package irvine.oeis.a207;

import irvine.oeis.ModularWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207096 Number of 0..4 arrays x(0..n-1) of n elements with each no smaller than the sum of its two previous neighbors modulo 5.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A207096 extends ArraySelector {

  /** Construct the sequence. */
  public A207096() {
    super(1, new ModularWindowArray(2), 1, n -> new int[] {n, 4});
  }
}
