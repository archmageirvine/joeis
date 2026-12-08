package irvine.oeis.a307;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a275.A275609;

/**
 * A307192 Positions of 4's in the square spiral in A275609.
 * @author Gregory Morse
 */
public class A307192 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A307192() {
    super(1, 0, new A275609(), 4);
  }
}
