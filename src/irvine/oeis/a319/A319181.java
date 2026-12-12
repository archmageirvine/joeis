package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.PrimeIndexFilter;

/**
 * A319181 Numbers that are not perfect powers but whose prime indices have a common divisor &gt; 1.
 * @author Gregory Morse
 */
public class A319181 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A319181() {
    super(1, p -> p.multiplicityGcd() == 1 && p.gcd(0).compareTo(Z.ONE) > 0);
  }
}
