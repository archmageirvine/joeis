package irvine.oeis.a308;

import irvine.oeis.a326.A326078;

/**
 * A308542 Number of subsets of {2..n} containing the product of any set of distinct elements whose product is &lt;= n.
 * @author Gregory Morse
 */
public class A308542 extends A326078 {

  /** Construct the sequence. */
  public A308542() {
    super(1, Rule.DISTINCT, One.EXCLUDED);
  }
}
