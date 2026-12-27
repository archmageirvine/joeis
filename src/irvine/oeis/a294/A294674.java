package irvine.oeis.a294;

import irvine.oeis.ConsecutiveFactorProducts;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000040;

/**
 * A294674 Numbers that are the product of any number of consecutive odd primes.
 * @author Gregory Morse
 */
public class A294674 extends PrependSequence {

  /** Construct the sequence. */
  public A294674() {
    super(1, new ConsecutiveFactorProducts(new A000040().skip(), 1), 1);
  }
}
