package irvine.oeis.a254;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A254461 Prime(n) is included iff prime(n) + n^3 is also prime.
 * @author Gregory Morse
 */
public class A254461 extends FilterSequence {

  /** Construct the sequence. */
  public A254461() {
    super(1, new A000040(), (n, p) -> p.add(Z.valueOf(n).pow(3)).isProbablePrime());
  }
}
