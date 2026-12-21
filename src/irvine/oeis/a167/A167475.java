package irvine.oeis.a167;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A167475 Primes p such that (p reversed)-10 is a square.
 * @author Gregory Morse
 */
public class A167475 extends FilterSequence {

  /** Construct the sequence. */
  public A167475() {
    super(1, new A000040(), n -> Functions.REVERSE.z(10, n).subtract(10).isSquare());
  }
}
