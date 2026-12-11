package irvine.oeis.a366;

import irvine.math.partition.PrimeIndexOrder;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A366740 Positive integers whose semiprime divisors do not all have different Heinz weights (sum of prime indices, A056239).
 * @author Gregory Morse
 */
public class A366740 extends FilterSequence {

  /** Construct the sequence. */
  public A366740() {
    super(1, new A000027(), n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(n);
      return p.repeatedSemiprimeWeight();
    });
  }
}
