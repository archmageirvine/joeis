package irvine.oeis.a403;

import irvine.math.partition.IntegerPartition;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A403986 Number of compositions of n in which each part multiplied by its multiplicity is a perfect square.
 * @author Gregory Morse
 */
public class A403986 extends LambdaSequence {

  /** Construct the sequence. */
  public A403986() {
    super(0, n -> IntegerPartition.iterate(n.intValue(), Z.ZERO, (sum, p) -> {
      for (int i = 0; i < p.length;) {
        final int start = i;
        while (i < p.length && p[i] == p[start]) {
          ++i;
        }
        if (!Predicates.SQUARE.is((i - start) * p[start])) {
          return sum;
        }
      }
      return sum.add(IntegerPartition.multiplicity(p));
    }));
  }
}
