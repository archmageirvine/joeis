package irvine.oeis.a255;

import irvine.oeis.ca.TernaryLaurentCoefficientCount;

/**
 * A255294 Number of 2's in expansion of F^n mod 3, where F = 1/x+2+x+1/y+y.
 * @author Gregory Morse
 */
public class A255294 extends TernaryLaurentCoefficientCount {

  /** Construct the sequence. */
  public A255294() {
    super(new int[] {3, 16, 3}, 2);
  }
}
