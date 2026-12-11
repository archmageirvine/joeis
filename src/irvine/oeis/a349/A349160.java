package irvine.oeis.a349;

import irvine.math.partition.PrimeIndexOrder;
import irvine.math.partition.PrimeIndexOrder.Alternating;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A349160 Numbers whose sum of prime indices is twice their reverse-alternating sum.
 * @author Gregory Morse
 */
public class A349160 extends FilterSequence {

  /** Construct the sequence. */
  public A349160() {
    super(1, new A000027(), n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(n);
      return p.weight().equals(p.alternating(Alternating.REVERSED).multiply2());
    });
  }
}
