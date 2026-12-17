package irvine.oeis.a247;

import irvine.oeis.base.Factorions;

/**
 * A247227 Numbers that divide the sum of the factorials of their digits in base 10.
 * @author Georg Fischer
 */
public class A247227 extends Factorions {

  /** Construct the sequence. */
  public A247227() {
    super(n -> sum(n) % n == 0);
  }
}
