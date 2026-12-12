package irvine.oeis.a339;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A339005 Numbers of the form prime(x) * prime(y) where x properly divides y. Squarefree semiprimes with divisible prime indices.
 * @author Gregory Morse
 */
public class A339005 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A339005() {
    super(1, p -> p.length() == p.distinct() && p.length() == 2 && p.pairs(Relation.DIVIDES, false, true));
  }
}
