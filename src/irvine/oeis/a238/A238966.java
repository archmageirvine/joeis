package irvine.oeis.a238;

import irvine.math.function.Functions;
import irvine.oeis.a129.A129129;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A238966 The number of distinct primes in divisor lattice in canonical order.
 * @author Gregory Morse
 */
public class A238966 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A238966() {
    super(0, new A129129(), Functions.BIG_OMEGA::z);
  }
}
