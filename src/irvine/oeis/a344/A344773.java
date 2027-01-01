package irvine.oeis.a344;

import irvine.math.z.Z;
import irvine.oeis.a342.A342915;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A344773 Number of divisors d of n for which A342915(d) = A342915(n), where A342915(n) = gcd(1+n, psi(n)).
 * @author Gregory Morse
 */
public class A344773 extends DivisorFoldSequence {

  private A344773(final A342915 s) {
    super(1, Z.ZERO, Z::add, (n, d) -> s.a(d).equals(s.a(n)) ? Z.ONE : Z.ZERO);
  }

  /** Construct the sequence. */
  public A344773() {
    this(new A342915());
  }
}
