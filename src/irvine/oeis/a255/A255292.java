package irvine.oeis.a255;

import irvine.oeis.ca.TernaryLaurentCoefficientCount;

/**
 * A255292 Number of 2's in expansion of F^n mod 3, where F = 1/x+1+x+1/y+y.
 * @author Gregory Morse
 */
public class A255292 extends TernaryLaurentCoefficientCount {

  /** Construct the sequence. */
  public A255292() {
    super(new int[] {3, 13, 3}, 2);
  }
}
