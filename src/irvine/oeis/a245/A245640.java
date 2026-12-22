package irvine.oeis.a245;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A245640 Prime numbers P such that 24*P^3-1 is also prime.
 * @author Gregory Morse
 */
public class A245640 extends FilterSequence {

  /** Construct the sequence. */
  public A245640() {
    super(1, new A000040(), n -> n.pow(3).multiply(24).subtract(1).isProbablePrime());
  }
}
