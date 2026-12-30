package irvine.oeis.a382;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A382486 Product of distinct prime divisors of n that are &lt;= sqrt(n).
 * @author Gregory Morse
 */
public class A382486 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A382486() {
    super(1, Z.ONE, Z::multiply, (n, d) -> d.square().compareTo(n) <= 0 && d.isProbablePrime() ? d : Z.ONE);
  }
}
