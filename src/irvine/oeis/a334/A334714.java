package irvine.oeis.a334;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a335.A335294;

/**
 * A334714 Partial sums of A335294.
 * @author Gregory Morse
 */
public class A334714 extends PartialSumSequence {

  /** Construct the sequence. */
  public A334714() {
    super(1, new A335294());
  }
}
