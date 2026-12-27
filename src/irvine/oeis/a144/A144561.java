package irvine.oeis.a144;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A144561 Prime p such that p^2+13p+23 is prime.
 * @author Gregory Morse
 */
public class A144561 extends FilterSequence {

  /** Construct the sequence. */
  public A144561() {
    super(1, new A000040(), n -> n.square().add(n.multiply(13)).add(23).isProbablePrime());
  }
}
