package irvine.oeis.a193;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.gf.WeightedPartitionFactors;

/**
 * A193749 Number of partitions of n into distinct parts that are squares or triangular numbers (A005214).
 * @author Gregory Morse
 */
public class A193749 extends WeightedPartitionFactors {

  /** Construct the sequence. */
  public A193749() {
    super(false, (k, r) -> r == 1 && (Predicates.SQUARE.is(k) || Predicates.TRIANGULAR.is(k)) ? Z.ONE : Z.ZERO);
  }
}
