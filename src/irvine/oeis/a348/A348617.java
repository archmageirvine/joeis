package irvine.oeis.a348;

import irvine.math.partition.PrimeIndexOrder;
import irvine.math.partition.PrimeIndexOrder.Alternating;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A348617 Numbers whose sum of prime indices is twice their negated alternating sum.
 * @author Gregory Morse
 */
public class A348617 extends FilterSequence {

  /** Construct the sequence. */
  public A348617() {
    super(1, new A000027(), n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(n);
      return p.weight().equals(p.alternating(Alternating.STANDARD).negate().multiply2());
    });
  }
}
