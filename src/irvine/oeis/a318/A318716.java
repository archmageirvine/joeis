package irvine.oeis.a318;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A318716 Heinz numbers of strict integer partitions with relatively prime parts in which no two parts are relatively prime.
 * @author Gregory Morse
 */
public class A318716 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A318716() {
    super(1, p -> p.length() == p.distinct() && p.gcd(0).isOne() && p.pairs(Relation.NONCOPRIME, false, false));
  }
}
