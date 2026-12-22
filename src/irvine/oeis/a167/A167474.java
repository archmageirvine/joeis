package irvine.oeis.a167;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A167474 Primes p such that (p reversed)+10 is a square.
 * @author Gregory Morse
 */
public class A167474 extends FilterSequence {

  /** Construct the sequence. */
  public A167474() {
    super(1, new A000040(), n -> Functions.REVERSE.z(10, n).add(10).isSquare());
  }
}
