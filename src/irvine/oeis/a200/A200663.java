package irvine.oeis.a200;

import irvine.oeis.ModularWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200663 Number of 0..3 arrays x(0..n-1) of n elements with each no smaller than the sum of its three previous neighbors modulo 4.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200663 extends ArraySelector {

  /** Construct the sequence. */
  public A200663() {
    super(1, new ModularWindowArray(3), 1, n -> new int[] {n, 3});
  }
}
