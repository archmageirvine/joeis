package irvine.oeis.a363;

import irvine.math.partition.PrimeIndexOrder;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A363261 The partial sums of the prime indices of n include half the sum of all prime indices of n.
 * @author Gregory Morse
 */
public class A363261 extends FilterSequence {

  /** Construct the sequence. */
  public A363261() {
    super(1, new A000027(), n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(n);
      return p.balancedPrefix();
    });
  }
}
