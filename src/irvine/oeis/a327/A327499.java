package irvine.oeis.a327;

import irvine.oeis.transform.FactorizationStatistic;

/**
 * A327499 Quotient of n over the maximum divisor of n whose prime multiplicities are distinct.
 * @author Gregory Morse
 */
public class A327499 extends FactorizationStatistic {

  /** Construct the sequence. */
  public A327499() {
    super(false, fs -> fs.product().divide(A327498.maximum(fs)));
  }
}
