package irvine.oeis.a218;

import irvine.oeis.DistinctSequence;

/**
 * A218610 Distinct values of A218788 in the order of appearance.
 * @author Gregory Morse
 */
public class A218610 extends DistinctSequence {

  /** Construct the sequence. */
  public A218610() {
    super(1, new A218788());
  }
}
