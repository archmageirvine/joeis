package irvine.oeis.a357;

import irvine.math.partition.PrimeIndexOrder;
import irvine.math.partition.PrimeIndexOrder.Alternating;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A357632 Numbers k such that the skew-alternating sum of the prime indices of k is 0.
 * @author Gregory Morse
 */
public class A357632 extends FilterSequence {

  /** Construct the sequence. */
  public A357632() {
    super(1, new A000027(), n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(n);
      return p.alternating(Alternating.SKEW).isZero();
    });
  }
}
