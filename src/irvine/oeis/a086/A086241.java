package irvine.oeis.a086;

import irvine.math.cr.PrimeCharacterSum;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A086241 Decimal expansion of value to which Sum_{k&gt;=1} d(k)/prime(k) appears to converge, where d(k)=-1 if p mod 3 = 1, d(k)=+1 if p mod 3 = 2 and d(k)=0 if p mod 3 = 0.
 * @author Gregory Morse
 */
public class A086241 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A086241() {
    super(0, PrimeCharacterSum.difference(3));
  }
}
