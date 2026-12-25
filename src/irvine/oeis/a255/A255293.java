package irvine.oeis.a255;

import irvine.oeis.ca.TernaryLaurentCoefficientCount;

/**
 * A255293 Number of 1's in expansion of F^n mod 3, where F = 1/x+2+x+1/y+y.
 * @author Gregory Morse
 */
public class A255293 extends TernaryLaurentCoefficientCount {

  /** Construct the sequence. */
  public A255293() {
    super(new int[] {3, 16, 3}, 1);
  }
}
