package irvine.oeis.a358;

import irvine.oeis.DistinctSequence;

/**
 * A358123 Distinct values of A358090, in order of appearance.
 * @author Gregory Morse
 */
public class A358123 extends DistinctSequence {

  /** Construct the sequence. */
  public A358123() {
    super(1, new A358090());
  }
}
