package irvine.oeis.a255;

import irvine.oeis.ca.TernaryLaurentCoefficientCount;

/**
 * A255288 Number of 2's in expansion of F^n mod 3, where F = 1/(x*y)+1/y+x/y+1/x+x+y/x+y+x*y.
 * @author Gregory Morse
 */
public class A255288 extends TernaryLaurentCoefficientCount {

  /** Construct the sequence. */
  public A255288() {
    super(new int[] {13, 10, 13}, 2);
  }
}
