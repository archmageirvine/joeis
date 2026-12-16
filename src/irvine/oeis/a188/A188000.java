package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188000 Number of nondecreasing arrangements of n numbers x(i) in -(n+5)..(n+5) with the sum of sign(x(i))*x(i)^2 zero.
 * @author Gregory Morse
 */
public class A188000 extends ArraySelector {

  /** Construct the sequence. */
  public A188000() {
    super(1, new SymmetricZeroSumArray(Rule.SIGNED_SQUARES), 1, n -> new int[] {n, 7});
  }
}
