package irvine.oeis.a208;

import irvine.oeis.a000.A000217;
import irvine.oeis.transform.PracticalPairCountSequence;

/**
 * A208244 Number of ways to write n as the sum of a practical number (A005153) and a triangular number (A000217).
 * @author Gregory Morse
 */
public class A208244 extends PracticalPairCountSequence {

  /** Construct the sequence. */
  public A208244() {
    super(1, new A000217(), n -> 0, n -> n);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    return isPractical(n - k);
  }
}
