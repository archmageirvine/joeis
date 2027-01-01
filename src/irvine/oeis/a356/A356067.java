package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A356067 Number of integer partitions of n into relatively prime prime-powers.
 * @author Gregory Morse
 */
public class A356067 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A356067() {
    super(0, false, p -> {
      int g = 0;
      for (final int v : p) {
        if (!Predicates.PRIME_POWER.is(v)) {
          return false;
        }
        g = Functions.GCD.i(g, v);
      }
      return g == 1;
    });
  }
}
