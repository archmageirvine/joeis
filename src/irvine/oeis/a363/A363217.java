package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;

/**
 * A363217 Odd powerful numbers that are not powers of primes.
 * @author Gregory Morse
 */
public class A363217 extends FilterSequence {

  /** Construct the sequence. */
  public A363217() {
    super(1, new A001694(), n -> n.isOdd() && Functions.OMEGA.i(n) > 1);
  }
}
