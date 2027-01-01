package irvine.oeis.a208;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A208294 Triangular numbers T from A000217 such that (4*T+1)/13 is prime.
 * @author Gregory Morse
 */
public class A208294 extends FilterSequence {

  /** Construct the sequence. */
  public A208294() {
    super(1, new A000217(), n -> n.mod(13) == 3 && n.multiply(4).add(1).divide(13).isProbablePrime());
  }
}
