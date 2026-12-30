package irvine.oeis.a218;

import irvine.oeis.DistinctSequence;

/**
 * A218609 Distinct values of A218787 in the order of appearance.
 * @author Gregory Morse
 */
public class A218609 extends DistinctSequence {

  /** Construct the sequence. */
  public A218609() {
    super(1, new A218787());
  }
}
