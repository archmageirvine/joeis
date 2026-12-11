package irvine.oeis.a349;

import irvine.math.partition.PrimeIndexOrder;
import irvine.math.partition.PrimeIndexOrder.Alternating;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A349159 Numbers whose sum of prime indices is twice their alternating sum.
 * @author Gregory Morse
 */
public class A349159 extends FilterSequence {

  /** Construct the sequence. */
  public A349159() {
    super(1, new A000027(), n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(n);
      return p.weight().equals(p.alternating(Alternating.STANDARD).multiply2());
    });
  }
}
