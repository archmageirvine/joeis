package irvine.oeis.a303;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A303282 Numbers whose prime indices have no common divisor other than 1 but are not pairwise coprime.
 * @author Gregory Morse
 */
public class A303282 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A303282() {
    super(1, p -> p.gcd(0).isOne() && !p.pairs(Relation.COPRIME, false, false));
  }
}
