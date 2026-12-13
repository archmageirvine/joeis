package irvine.oeis.a200;

import irvine.oeis.ModularWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200250 Number of 0..7 arrays x(0..n-1) of n elements with each no smaller than the sum of its previous elements modulo 8.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200250 extends ArraySelector {

  /** Construct the sequence. */
  public A200250() {
    super(1, new ModularWindowArray(0), 1, n -> new int[] {n, 7});
  }
}
