package irvine.oeis.a255;

import irvine.oeis.ca.TernaryLaurentCoefficientCount;

/**
 * A255290 Number of 2's in expansion of F^n mod 3, where F = 1/(x*y)+2/y+x/y+2/x+2*x+y/x+2*y+x*y.
 * @author Gregory Morse
 */
public class A255290 extends TernaryLaurentCoefficientCount {

  /** Construct the sequence. */
  public A255290() {
    super(new int[] {16, 20, 16}, 2);
  }
}
