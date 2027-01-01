package irvine.oeis.a102;

import irvine.math.function.Functions;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A102845 Number of prime factors of the sum of the first n odd primes.
 * @author Gregory Morse
 */
public class A102845 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A102845() {
    super(1, new PartialSumSequence(new A000040().skip(1)), Functions.BIG_OMEGA::z);
  }
}
