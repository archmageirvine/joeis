package irvine.oeis.a184;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A184902 Primes that are not factors of m^2 + m + 11 (A048058).
 * @author Gregory Morse
 */
public class A184902 extends FilterSequence {

  /** Construct the sequence. */
  public A184902() {
    super(1, new A000040(), n -> Functions.JACOBI.z(n, Z.valueOf(43)).equals(Z.valueOf(-1)));
  }
}
