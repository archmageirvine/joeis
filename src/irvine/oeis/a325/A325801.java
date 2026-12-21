package irvine.oeis.a325;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000005;
import irvine.oeis.a299.A299701;

/**
 * A325801 Number of divisors of n minus the number of distinct positive subset-sums of the prime indices of n.
 * @author Gregory Morse
 */
public class A325801 extends Combiner {

  /** Construct the sequence. */
  public A325801() {
    super(1, new A000005(), new A299701(), SUBTRACT);
  }
}
