package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;

/**
 * A173268 Fibonacci numbers that produce primes when their digits are reversed.
 * @author Gregory Morse
 */
public class A173268 extends FilterSequence {

  /** Construct the sequence. */
  public A173268() {
    super(1, new A000045(), n -> Functions.REVERSE.z(n).isProbablePrime());
  }
}
