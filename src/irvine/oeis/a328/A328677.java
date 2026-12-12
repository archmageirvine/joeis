package irvine.oeis.a328;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A328677 Numbers whose distinct prime indices are relatively prime and pairwise indivisible.
 * @author Gregory Morse
 */
public class A328677 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A328677() {
    super(1, p -> p.gcd(0).isOne() && p.pairs(Relation.INDIVISIBLE, true, false));
  }
}
