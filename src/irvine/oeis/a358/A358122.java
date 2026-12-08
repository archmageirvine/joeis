package irvine.oeis.a358;

import irvine.oeis.DistinctSequence;

/**
 * A358122 Distinct values of A358086, in order of appearance.
 * @author Gregory Morse
 */
public class A358122 extends DistinctSequence {

  /** Construct the sequence. */
  public A358122() {
    super(1, new A358086());
  }
}
