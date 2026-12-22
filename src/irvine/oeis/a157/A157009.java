package irvine.oeis.a157;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A157009 Primes p such that 3 = abs(largest digit of p - sum of all the other digits of p).
 * @author Gregory Morse
 */
public class A157009 extends FilterSequence {

  /** Construct the sequence. */
  public A157009() {
    super(1, new A000040(), n ->
      Functions.DIGIT_MAX.z(10, n).multiply(2).subtract(Functions.DIGIT_SUM.z(10,
        n)).abs().equals(Z.valueOf(3)));
  }
}
