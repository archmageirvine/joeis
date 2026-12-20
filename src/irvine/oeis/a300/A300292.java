package irvine.oeis.a300;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000312;

/**
 * A300292 Numbers k such that k^k + 9 is a prime.
 * @author Georg Fischer
 */
public class A300292 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A300292() {
    super(1, 0, new A000312(), t -> t.add(9).isProbablePrime());
  }
}
