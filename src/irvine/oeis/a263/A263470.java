package irvine.oeis.a263;

import irvine.oeis.PartialSumSequence;

/**
 * A263470 Total number of positive integers &lt; 10^n with multiplicative digital root value 0.
 * @author Gregory Morse
 */
public class A263470 extends PartialSumSequence {

  /** Construct the sequence. */
  public A263470() {
    super(1, new A263476());
  }
}
