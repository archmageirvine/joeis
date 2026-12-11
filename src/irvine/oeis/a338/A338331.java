package irvine.oeis.a338;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A338331 Numbers whose set of distinct prime indices (A304038) is pairwise coprime, where a singleton is always considered coprime.
 * @author Gregory Morse
 */
public class A338331 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A338331() {
    super(1, p -> p.pairs(Relation.COPRIME, true, false));
  }
}
