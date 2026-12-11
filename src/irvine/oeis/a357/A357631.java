package irvine.oeis.a357;

import irvine.math.partition.PrimeIndexOrder;
import irvine.math.partition.PrimeIndexOrder.Alternating;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A357631 Numbers k such that the half-alternating sum of the prime indices of k is 0.
 * @author Gregory Morse
 */
public class A357631 extends FilterSequence {

  /** Construct the sequence. */
  public A357631() {
    super(1, new A000027(), n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(n);
      return p.alternating(Alternating.HALF).isZero();
    });
  }
}
