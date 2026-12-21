package irvine.oeis.a290;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A290944 Primes p such that sum of digits of p^3 is a perfect square.
 * @author Gregory Morse
 */
public class A290944 extends FilterSequence {

  /** Construct the sequence. */
  public A290944() {
    super(1, new A000040(), n -> Functions.DIGIT_SUM.z(10, n.pow(3)).isSquare());
  }
}
