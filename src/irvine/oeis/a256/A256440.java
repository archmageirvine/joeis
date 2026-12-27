package irvine.oeis.a256;

import irvine.oeis.triangle.DivisorChainRows;

/**
 * A256440 Regular triangle where the n-th row lists the integers k between 1 and n ordered by increasing value of sigma(k)/k where sigma is the sum of divisors, A000203.
 * @author Gregory Morse
 */
public class A256440 extends DivisorChainRows {

  /** Construct the sequence. */
  public A256440() {
    super(1, DivisorChainRows::abundanceOrder);
  }
}
