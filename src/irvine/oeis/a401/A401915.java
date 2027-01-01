package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.a112.A112622;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A401915 Number of divisors d of n for which A112622(d)*d is equal to n, where A112622 is multiplicative with a(p^e) = e^e.
 * @author Gregory Morse
 */
public class A401915 extends DivisorFoldSequence {

  private A401915(final A112622 s) {
    super(1, Z.ZERO, Z::add, (n, d) -> s.a(d).multiply(d).equals(n) ? Z.ONE : Z.ZERO);
  }

  /** Construct the sequence. */
  public A401915() {
    this(new A112622());
  }
}
