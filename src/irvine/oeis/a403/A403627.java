package irvine.oeis.a403;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a051.A051037;

/**
 * A403627 5-smooth perfect powers: numbers of the form 2^i * 3^j * 5^k with i,j,k &gt;= 0 and gcd(i, j, k) != 1.
 * @author Gregory Morse
 */
public class A403627 extends FilterSequence {

  /** Construct the sequence. */
  public A403627() {
    super(1, new A051037(), n -> n.isOne() || Predicates.POWER.is(n));
  }
}
