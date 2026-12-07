package irvine.oeis.a307;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a275.A275609;

/**
 * A307190 Positions of 2's in the square spiral in A275609.
 * @author Gregory Morse
 */
public class A307190 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A307190() {
    super(1, 0, new A275609(), 2);
  }
}
