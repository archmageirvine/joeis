package irvine.oeis.a403;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a098.A098551;

/**
 * A403597 allocated for Alex Ratushnyak.
 * @author Sean A. Irvine
 */
public class A403597 extends PartialSumSequence {

  /** Construct the sequence. */
  public A403597() {
    super(1, new DifferenceSequence(new A098551().prepend(0), true));
  }
}
