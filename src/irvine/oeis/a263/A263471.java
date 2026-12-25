package irvine.oeis.a263;

import irvine.oeis.PartialSumSequence;

/**
 * A263471 Total number of positive integers &lt; 10^n with multiplicative digital root value 2.
 * @author Gregory Morse
 */
public class A263471 extends PartialSumSequence {

  /** Construct the sequence. */
  public A263471() {
    super(1, new A263477());
  }
}
