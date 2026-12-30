package irvine.oeis.a374;

import irvine.oeis.DistinctSequence;

/**
 * A374789 Distinct values of A374560, in order of appearance, with offset 0.
 * @author Gregory Morse
 */
public class A374789 extends DistinctSequence {

  /** Construct the sequence. */
  public A374789() {
    super(0, new A374560());
  }
}
