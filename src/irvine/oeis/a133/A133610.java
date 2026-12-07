package irvine.oeis.a133;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a053.A053616;

/**
 * A133610 Partial sums of pyramidal sequence A053616.
 * @author Sean A. Irvine
 */
public class A133610 extends PartialSumSequence {

  /** Construct the sequence. */
  public A133610() {
    super(new A053616().prepend(0));
  }
}
