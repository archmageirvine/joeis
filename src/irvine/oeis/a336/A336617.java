package irvine.oeis.a336;

import irvine.oeis.a327.A327498;
import irvine.oeis.transform.FactorizationStatistic;

/**
 * A336617 a(n) = n!/d where d = A336616(n) is the maximum divisor of n! with distinct prime multiplicities.
 * @author Gregory Morse
 */
public class A336617 extends FactorizationStatistic {

  /** Construct the sequence. */
  public A336617() {
    super(true, fs -> fs.product().divide(A327498.maximum(fs)));
  }
}
