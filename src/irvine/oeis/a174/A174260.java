package irvine.oeis.a174;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A174260 Prime numbers p such that the concatenation p//1331 is a prime number.
 * @author Gregory Morse
 */
public class A174260 extends FilterSequence {

  /** Construct the sequence. */
  public A174260() {
    super(1, new A000040(), p -> p.multiply(10000).add(1331).isProbablePrime());
  }
}
