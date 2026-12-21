package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A156620 Primes p such that p^2 - 2 is a 5-almost prime.
 * @author Gregory Morse
 */
public class A156620 extends FilterSequence {

  /** Construct the sequence. */
  public A156620() {
    super(1, new A000040(), p -> Functions.BIG_OMEGA.i(p.square().subtract(2)) == 5);
  }
}
