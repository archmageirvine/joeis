package irvine.oeis.a134;

import irvine.oeis.PartialSumSequence;

/**
 * A134421 Partial sums of A134021.
 * @author Gregory Morse
 */
public class A134421 extends PartialSumSequence {

  /** Construct the sequence. */
  public A134421() {
    super(0, new A134021());
  }
}
