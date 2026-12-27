package irvine.oeis.a375;

import irvine.math.predicate.Predicates;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A375732 a(n) is the number of partitions of n having a cube number of parts whose sum of cubes is a cube.
 * @author Gregory Morse
 */
public class A375732 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A375732() {
    super(0, true, p -> {
      if (!Predicates.CUBE.is(p.length)) {
        return false;
      }
      long sum = 0;
      for (final int v : p) {
        sum = Math.addExact(sum, Math.multiplyExact((long) v * v, v));
      }
      return Predicates.CUBE.is(sum);
    });
  }
}
