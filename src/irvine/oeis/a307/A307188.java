package irvine.oeis.a307;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a275.A275609;

/**
 * A307188 Positions of 0's in the square spiral in A275609.
 * @author Gregory Morse
 */
public class A307188 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A307188() {
    super(1, 0, new A275609(), 0);
  }
}
