package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.math.partition.PrimeIndexPartition;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A353333 Number of ways to write n as a product of the terms of A340784 larger than 1; a(1) = 1 by convention (an empty product).
 * @author Gregory Morse
 */
public class A353333 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A353333() {
    super(d -> (Functions.BIG_OMEGA.i(d) & 1) == 0 && new PrimeIndexPartition(d).weight().isEven(), false);
  }
}
