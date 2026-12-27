package irvine.oeis.a334;

import irvine.oeis.ConsecutiveFactorProducts;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000217;

/**
 * A334129 Numbers that can be written as a product of one or more consecutive triangular numbers.
 * @author Gregory Morse
 */
public class A334129 extends PrependSequence {

  /** Construct the sequence. */
  public A334129() {
    super(1, new ConsecutiveFactorProducts(new A000217().skip(2), 1), 0, 1);
  }
}
