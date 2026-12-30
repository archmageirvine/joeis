package irvine.oeis.a254;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a187.A187747;

/**
 * A254227 Numbers such that the n-th decimal digit of Pi is one larger than the n-th decimal digit of e.
 * @author Gregory Morse
 */
public class A254227 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A254227() {
    super(1, 1, new A187747().skip(), 1);
  }
}
