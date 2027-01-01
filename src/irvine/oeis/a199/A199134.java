package irvine.oeis.a199;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a065.A065188;

/**
 * A199134 Indices of Greedy Queens (see A065188) below main diagonal.
 * @author Gregory Morse
 */
public class A199134 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A199134() {
    super(1, 1, new A065188(), (n, k) -> k.intValueExact() < n);
  }
}
