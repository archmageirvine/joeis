package irvine.oeis.a328;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A328336 Numbers with no consecutive prime indices relatively prime.
 * @author Gregory Morse
 */
public class A328336 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A328336() {
    super(1, p -> p.pairs(Relation.NONCOPRIME, false, true));
  }
}
