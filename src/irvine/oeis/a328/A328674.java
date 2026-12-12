package irvine.oeis.a328;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A328674 Numbers whose distinct prime indices have no consecutive divisible parts.
 * @author Gregory Morse
 */
public class A328674 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A328674() {
    super(1, p -> p.pairs(Relation.INDIVISIBLE, true, true));
  }
}
