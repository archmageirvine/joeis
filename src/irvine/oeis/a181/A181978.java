package irvine.oeis.a181;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A181978 Indices of primes in A181938.
 * @author Gregory Morse
 */
public class A181978 extends FilterSequence {

  /** Construct the sequence. */
  public A181978() {
    super(1, new A000027().skip(1), k -> Functions.PRIME.z(k).mod(6) == 1 && Functions.PRIME.z(k.subtract(1)).mod(6) == 5 && Functions.PRIME.z(k.add(1)).mod(6) == 5);
  }
}
