package irvine.oeis.a318;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A318719 Heinz numbers of strict integer partitions in which no two parts are relatively prime.
 * @author Gregory Morse
 */
public class A318719 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A318719() {
    super(1, p -> p.length() == p.distinct() && p.pairs(Relation.NONCOPRIME, false, false));
  }
}
