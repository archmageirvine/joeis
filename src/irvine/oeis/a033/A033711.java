package irvine.oeis.a033;

import irvine.oeis.PartialSumSequence;

/**
 * A033711 Number of fancy repdigit polyhedral numbers with &lt;=n digits.
 * @author Gregory Morse
 */
public class A033711 extends PartialSumSequence {

  /** Construct the sequence. */
  public A033711() {
    super(1, new A033710());
  }
}
