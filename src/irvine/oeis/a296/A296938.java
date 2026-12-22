package irvine.oeis.a296;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A296938 Rational primes that decompose in the field Q(sqrt(17)).
 * @author Gregory Morse
 */
public class A296938 extends FilterSequence {

  /** Construct the sequence. */
  public A296938() {
    super(1, new A000040(), n -> Functions.JACOBI.z(n, Z.valueOf(17)).equals(Z.valueOf(1)));
  }
}
