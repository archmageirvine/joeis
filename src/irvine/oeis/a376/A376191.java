package irvine.oeis.a376;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a375.A375564;

/**
 * A376191 Indices of prime terms in A375564, and also the index where the n-th prime appears.
 * @author Gregory Morse
 */
public class A376191 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376191() {
    super(1, 1, new A375564(), FilterSequence.PRIME);
  }
}
