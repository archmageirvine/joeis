package irvine.oeis.a353;

import irvine.math.partition.PrimeIndexOrder;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A353866 Heinz numbers of rucksack partitions. Every prime-power divisor has a different sum of prime indices.
 * @author Gregory Morse
 */
public class A353866 extends FilterSequence {

  /** Construct the sequence. */
  public A353866() {
    super(1, new A000027(), n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(n);
      return p.distinctPrimePowerWeights();
    });
  }
}
