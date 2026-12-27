package irvine.oeis.a320;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.InverseTotientSums;

/**
 * A320061 Numbers k such that A215240(k) is prime.
 * @author Gregory Morse
 */
public class A320061 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A320061() {
    super(1, 1, new InverseTotientSums(), t -> t.isProbablePrime());
  }
}
