package irvine.oeis.a263;

import irvine.oeis.PartialSumSequence;

/**
 * A263474 Total number of positive integers &lt; 10^n with multiplicative digital root value 6.
 * @author Gregory Morse
 */
public class A263474 extends PartialSumSequence {

  /** Construct the sequence. */
  public A263474() {
    super(1, new A263480());
  }
}
