package irvine.oeis.a033;

import irvine.oeis.PartialSumSequence;

/**
 * A033709 Number of simple repdigit polyhedral numbers with &lt;=n digits.
 * @author Gregory Morse
 */
public class A033709 extends PartialSumSequence {

  /** Construct the sequence. */
  public A033709() {
    super(1, new A033708());
  }
}
