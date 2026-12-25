package irvine.oeis.a255;

import irvine.oeis.ca.TernaryLaurentCoefficientCount;

/**
 * A255287 Number of 1's in expansion of F^n mod 3, where F = 1/(x*y)+1/y+x/y+1/x+x+y/x+y+x*y.
 * @author Gregory Morse
 */
public class A255287 extends TernaryLaurentCoefficientCount {

  /** Construct the sequence. */
  public A255287() {
    super(new int[] {13, 10, 13}, 1);
  }
}
