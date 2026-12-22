package irvine.oeis.a246;

import irvine.oeis.FilterSequence;

/**
 * A246334 First bisection of A246333.
 * @author Gregory Morse
 */
public class A246334 extends FilterSequence {

  /** Construct the sequence. */
  public A246334() {
    super(0, new A246333(), (k, v) -> (k & 1) == 0);
  }
}
