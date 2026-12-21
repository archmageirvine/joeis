package irvine.oeis.a158;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A158201 Primes with sum of largest digit and final digit is a prime.
 * @author Gregory Morse
 */
public class A158201 extends FilterSequence {

  /** Construct the sequence. */
  public A158201() {
    super(1, new A000040(), p -> Z.valueOf(Functions.DIGIT_MAX.l(p) + p.mod(10)).isProbablePrime());
  }
}
