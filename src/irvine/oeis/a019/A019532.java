package irvine.oeis.a019;

import java.util.function.LongFunction;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A019532 Numbers k such that Fibonacci(k) divides k!.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A019532 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param count number of solutions
   * @param function number to test for divisibility by the Fibonacci number
   */
  protected A019532(final int count, final LongFunction<Z> function) {
    super(1, FINITE, new Z[0]);
    for (long k = 1; size() < count; ++k) {
      if (function.apply(k).mod(Functions.FIBONACCI.z(k)).isZero()) {
        add(Z.valueOf(k));
      }
    }
  }

  /** Construct the sequence. */
  public A019532() {
    this(9, Functions.FACTORIAL::z);
  }
}
