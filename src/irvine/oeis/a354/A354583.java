package irvine.oeis.a354;

import irvine.math.partition.PrimeIndexOrder;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A354583 Heinz numbers of non-rucksack partitions: not every prime-power divisor has a different sum of prime indices.
 * @author Gregory Morse
 */
public class A354583 extends FilterSequence {

  /** Construct the sequence. */
  public A354583() {
    super(1, new A000027(), n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(n);
      return !p.distinctPrimePowerWeights();
    });
  }
}
