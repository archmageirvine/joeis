package irvine.oeis.a318;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A318992 Numbers whose consecutive prime indices are not all divisible.
 * @author Gregory Morse
 */
public class A318992 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A318992() {
    super(1, p -> !p.pairs(Relation.DIVIDES, false, true));
  }
}
