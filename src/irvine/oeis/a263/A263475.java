package irvine.oeis.a263;

import irvine.oeis.PartialSumSequence;

/**
 * A263475 Total number of positive integers &lt; 10^n with multiplicative digital root value 8.
 * @author Gregory Morse
 */
public class A263475 extends PartialSumSequence {

  /** Construct the sequence. */
  public A263475() {
    super(1, new A263481());
  }
}
