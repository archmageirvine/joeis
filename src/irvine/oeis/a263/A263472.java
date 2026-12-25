package irvine.oeis.a263;

import irvine.oeis.PartialSumSequence;

/**
 * A263472 Total number of positive integers &lt; 10^n with multiplicative digital root value 4.
 * @author Gregory Morse
 */
public class A263472 extends PartialSumSequence {

  /** Construct the sequence. */
  public A263472() {
    super(1, new A263478());
  }
}
