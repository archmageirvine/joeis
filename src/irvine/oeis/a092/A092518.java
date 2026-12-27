package irvine.oeis.a092;

import irvine.math.function.Functions;
import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A092518 Primes p with no zero digits such that (the digit product of p) plus p is also prime.
 * @author Gregory Morse
 */
public class A092518 extends FilterSequence {

  /** Construct the sequence. */
  public A092518() {
    super(1, new A000040(), p -> p.add(Functions.DIGIT_PRODUCT.z(10, p)).isPrime() && ZUtils.digitCounts(p)[0] == 0);
  }
}
