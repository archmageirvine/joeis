package irvine.oeis.a254;

import irvine.oeis.base.Factorions;

/**
 * A254499 Amicable factorions.
 * @author Georg Fischer
 */
public class A254499 extends Factorions {

  /** Construct the sequence. */
  public A254499() {
    super(n -> sum(sum(n)) == n);
  }
}
