package irvine.oeis.a275;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a065.A065188;

/**
 * A275884 Indices of Greedy Queens (see A065188) on or above the main diagonal.
 * @author Gregory Morse
 */
public class A275884 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A275884() {
    super(1, 1, new A065188(), (n, k) -> k.intValueExact() >= n);
  }
}
