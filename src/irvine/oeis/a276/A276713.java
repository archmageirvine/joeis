package irvine.oeis.a276;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000005;

/**
 * A276713 Numbers n such that n and n+3 have the same number of divisors (A000005).
 * @author Gregory Morse
 */
public class A276713 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A276713() {
    super(1, 1, new A000005(), (k, v) -> v.equals(Functions.SIGMA0.z((long) k + 3)));
  }
}
