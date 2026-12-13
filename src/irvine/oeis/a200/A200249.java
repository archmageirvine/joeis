package irvine.oeis.a200;

import irvine.oeis.ModularWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200249 Number of 0..5 arrays x(0..n-1) of n elements with each no smaller than the sum of its previous elements modulo 6.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200249 extends ArraySelector {

  /** Construct the sequence. */
  public A200249() {
    super(1, new ModularWindowArray(0), 1, n -> new int[] {n, 5});
  }
}
