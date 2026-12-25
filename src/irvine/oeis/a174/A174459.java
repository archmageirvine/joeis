package irvine.oeis.a174;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a006.A006143;

/**
 * A174459 Partial sums of A006143.
 * @author Gregory Morse
 */
public class A174459 extends PartialSumSequence {

  /** Construct the sequence. */
  public A174459() {
    super(4, new A006143());
  }
}
