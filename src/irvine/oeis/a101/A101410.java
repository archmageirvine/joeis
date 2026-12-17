package irvine.oeis.a101;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A101410 Divisors of 100K, reversed.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A101410 extends FiniteSequence {

  /** Construct the sequence. */
  public A101410() {
    super(1, FINITE, new Z[0]);
    for (final Z d : Jaguar.factor(100000).divisorsSorted()) {
      add(Functions.REVERSE.z(d));
    }
  }
}
