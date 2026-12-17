package irvine.oeis.a014;

import irvine.oeis.base.Factorions;

/**
 * A014080 Factorions: equal to the sum of the factorials of their digits in base 10 (cf. A061602).
 * @author Sean A. Irvine
 */
public class A014080 extends Factorions {

  /** Construct the sequence. */
  public A014080() {
    super(n -> sum(n) == n);
  }
}
