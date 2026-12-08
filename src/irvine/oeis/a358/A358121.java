package irvine.oeis.a358;

import irvine.oeis.DistinctSequence;

/**
 * A358121 Distinct values of A358085, in order of appearance.
 * @author Gregory Morse
 */
public class A358121 extends DistinctSequence {

  /** Construct the sequence. */
  public A358121() {
    super(1, new A358085());
  }
}
