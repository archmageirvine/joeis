package irvine.oeis.a033;

import irvine.oeis.DistinctSequence;

/**
 * A033704 Fancy primitive repdigit polygonal numbers.
 * @author Gregory Morse
 */
public class A033704 extends DistinctSequence {

  /** Construct the sequence. */
  public A033704() {
    super(1, new A033705());
  }
}
