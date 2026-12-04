package irvine.oeis.a389;

import irvine.factor.util.PrimeShiftFactors;
import irvine.oeis.transform.PrimeShiftStatisticSequence;

/**
 * A389092 Pythagorean prime shift, variant: fully multiplicative with a(2) = 3, a(A002144(n)) = A002144(1+n) and a(A002145(n)) = a(A002145(1+n)) for all n &gt;= 1, where A002144 and A002145 give the primes of the form 4k+1 and 4k+3 respectively.
 * @author Gregory Morse
 */
public class A389092 extends PrimeShiftStatisticSequence {

  /** Construct the sequence. */
  public A389092() {
    super(PrimeShiftFactors.sameResidue(), 1, (f, g) -> g.product());
  }
}
