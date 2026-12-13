package irvine.oeis.a200;

import irvine.oeis.ModularWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200463 Number of 0..2 arrays x(0..n-1) of n elements with each no smaller than the sum of its four previous neighbors modulo 3.
 * @author Gregory Morse
 */
public class A200463 extends ArraySelector {

  /** Construct the sequence. */
  public A200463() {
    super(1, new ModularWindowArray(4), 1, n -> new int[] {n, 2});
  }
}
