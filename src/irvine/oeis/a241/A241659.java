package irvine.oeis.a241;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A241659 Primes p such that p^3 + 2 is semiprime.
 * @author Gregory Morse
 */
public class A241659 extends FilterSequence {

  /** Construct the sequence. */
  public A241659() {
    super(1, new A000040(), n -> Functions.BIG_OMEGA.z(n.pow(3).add(2)).equals(Z.valueOf(2)));
  }
}
