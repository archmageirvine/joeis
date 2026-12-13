package irvine.oeis.a200;

import irvine.oeis.ModularWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200662 Number of 0..2 arrays x(0..n-1) of n elements with each no smaller than the sum of its three previous neighbors modulo 3.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200662 extends ArraySelector {

  /** Construct the sequence. */
  public A200662() {
    super(1, new ModularWindowArray(3), 1, n -> new int[] {n, 2});
  }
}
