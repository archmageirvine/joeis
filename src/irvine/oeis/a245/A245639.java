package irvine.oeis.a245;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A245639 Prime numbers P such that 8*P^2-1 is also prime.
 * @author Gregory Morse
 */
public class A245639 extends FilterSequence {

  /** Construct the sequence. */
  public A245639() {
    super(1, new A000040(), n -> n.square().multiply(8).subtract(1).isProbablePrime());
  }
}
