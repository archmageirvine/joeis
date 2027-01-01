package irvine.oeis.a255;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A255429 Numbers with a prime number of nontrivial divisors.
 * @author Gregory Morse
 */
public class A255429 extends FilterSequence {

  /** Construct the sequence. */
  public A255429() {
    super(1, new A000027(), k -> Functions.SIGMA0.z(k).subtract(2).isProbablePrime());
  }
}
