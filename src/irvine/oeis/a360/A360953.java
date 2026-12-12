package irvine.oeis.a360;

import irvine.math.partition.PrimeIndexOrder;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A360953 Numbers whose right half of prime indices (exclusive) adds up to half the total sum of prime indices.
 * @author Gregory Morse
 */
public class A360953 extends FilterSequence {

  /** Construct the sequence. */
  public A360953() {
    super(1, new A000027(), n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(n);
      return p.half(true, false).multiply2().equals(p.weight());
    });
  }
}
