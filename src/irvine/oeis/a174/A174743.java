package irvine.oeis.a174;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a076.A076766;

/**
 * A174743 Partial sums of A076766.
 * @author Gregory Morse
 */
public class A174743 extends PartialSumSequence {

  /** Construct the sequence. */
  public A174743() {
    super(0, new A076766());
  }
}
