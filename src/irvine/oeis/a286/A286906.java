package irvine.oeis.a286;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.PracticalDivisorProducts;

/**
 * A286906 Unitary phi-practical numbers: numbers k such that each m &lt; k is a sum of a subset of {uphi(d) : d | k, gcd(d,k/d)=1}, where uphi is the unitary totient function (A047994).
 * @author Gregory Morse
 */
public class A286906 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A286906() {
    super(1, 1, PracticalDivisorProducts::isUnitaryTotient);
  }
}
