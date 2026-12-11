package irvine.oeis.a335;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A335241 Numbers whose prime indices are not pairwise coprime, where a singleton is not coprime unless it is {1}.
 * @author Gregory Morse
 */
public class A335241 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A335241() {
    super(1, p -> !(p.length() > 1 || p.containsOne()) || !p.pairs(Relation.COPRIME, false, false));
  }
}
