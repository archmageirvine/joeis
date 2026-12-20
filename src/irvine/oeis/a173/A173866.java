package irvine.oeis.a173;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000108;

/**
 * A173866 Catalan numbers that are averages of twin prime pairs.
 * @author Georg Fischer
 */
public class A173866 extends FilterSequence {

  /** Construct the sequence. */
  public A173866() {
    super(1, new A000108(), c -> c.subtract(1).isProbablePrime() && c.add(1).isProbablePrime());
  }
}
