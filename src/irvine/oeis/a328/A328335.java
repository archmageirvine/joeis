package irvine.oeis.a328;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A328335 Numbers whose consecutive prime indices are relatively prime.
 * @author Gregory Morse
 */
public class A328335 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A328335() {
    super(1, p -> p.pairs(Relation.COPRIME, false, true));
  }
}
