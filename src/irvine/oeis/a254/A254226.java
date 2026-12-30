package irvine.oeis.a254;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a187.A187747;

/**
 * A254226 Numbers n such that the n-th decimal digit of e = 1 + the n-th decimal digit of Pi.
 * @author Gregory Morse
 */
public class A254226 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A254226() {
    super(1, 1, new A187747().skip(), -1);
  }
}
