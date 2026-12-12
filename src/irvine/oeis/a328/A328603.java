package irvine.oeis.a328;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A328603 Numbers whose prime indices have no consecutive divisible parts, meaning no prime index is a divisor of the next-smallest prime index, counted with multiplicity.
 * @author Gregory Morse
 */
public class A328603 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A328603() {
    super(1, p -> p.pairs(Relation.INDIVISIBLE, false, true));
  }
}
