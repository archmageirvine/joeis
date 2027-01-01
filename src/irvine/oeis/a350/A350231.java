package irvine.oeis.a350;

import irvine.oeis.DistinctSequence;

/**
 * A350231 Distinct values in A350228, in order of appearance.
 * @author Gregory Morse
 */
public class A350231 extends DistinctSequence {

  /** Construct the sequence. */
  public A350231() {
    super(1, new A350228());
  }
}
