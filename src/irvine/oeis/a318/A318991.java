package irvine.oeis.a318;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A318991 Numbers whose consecutive prime indices are divisible. Heinz numbers of integer partitions in which each part is divisible by the next.
 * @author Gregory Morse
 */
public class A318991 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A318991() {
    super(1, p -> p.pairs(Relation.DIVIDES, false, true));
  }
}
