package irvine.oeis.a251;

import irvine.oeis.DistinctSequence;

/**
 * A251595 Distinct terms in A251416.
 * @author Gregory Morse
 */
public class A251595 extends DistinctSequence {

  /** Construct the sequence. */
  public A251595() {
    super(1, new A251416());
  }
}
