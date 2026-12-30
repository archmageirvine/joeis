package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A333806 Number of distinct prime divisors of n that are &lt; sqrt(n).
 * @author Gregory Morse
 */
public class A333806 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A333806() {
    super(1, Z.ZERO, Z::add, (n, d) -> d.square().compareTo(n) < 0 && d.isProbablePrime() ? Z.ONE : Z.ZERO);
  }
}
