package irvine.oeis.a161;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A161611 Primes that are a sum of 7 consecutive Fibonacci numbers.
 * @author Gregory Morse
 */
public class A161611 extends FilterSequence {

  /** Construct the sequence. */
  public A161611() {
    super(1, new SimpleTransformSequence(0, new A000045(), (k, n) -> Functions.FIBONACCI.z(k + 8).subtract(Functions.FIBONACCI.z(k + 1))), n -> n.signum() > 0 && n.isProbablePrime());
  }
}
