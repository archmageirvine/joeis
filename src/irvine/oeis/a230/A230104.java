package irvine.oeis.a230;

import irvine.oeis.FilterPositionSequence;

/**
 * A230104 Numbers k such that m + (product of digits of m) is never equal to k.
 * @author Gregory Morse
 */
public class A230104 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A230104() {
    super(1, 0, new A230103(), ZERO);
  }
}
