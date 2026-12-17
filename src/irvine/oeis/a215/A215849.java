package irvine.oeis.a215;

import irvine.oeis.base.Factorions;

/**
 * A215849 Numbers that are 1 more or less than the sum of the factorials of their digits.
 * @author Georg Fischer
 */
public class A215849 extends Factorions {

  /** Construct the sequence. */
  public A215849() {
    super(n -> Math.abs(sum(n) - n) == 1);
  }
}
