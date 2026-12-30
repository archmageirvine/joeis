package irvine.oeis.a204;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a030.A030101;

/**
 * A204232 Numbers whose binary reversal is prime.
 * @author Gregory Morse
 */
public class A204232 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A204232() {
    super(1, 0, new A030101(), PRIME);
  }
}
