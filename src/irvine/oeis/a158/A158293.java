package irvine.oeis.a158;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A158293 Primes whose digit sum is a multiple of 10.
 * @author Gregory Morse
 */
public class A158293 extends FilterSequence {

  /** Construct the sequence. */
  public A158293() {
    super(1, new A000040(), n -> Functions.DIGIT_SUM.z(10, n).mod(Z.valueOf(10)).equals(Z.valueOf(0)));
  }
}
