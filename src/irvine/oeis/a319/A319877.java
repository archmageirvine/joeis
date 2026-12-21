package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A319877 Numbers whose product of prime indices (A003963) is a square of a squarefree number (A062503).
 * @author Gregory Morse
 */
public class A319877 extends PrimeIndexPredicateSequence {

  // The empty partition is included separately, but nonempty partitions of ones are excluded.
  static boolean squareOfSquareFree(final long n) {
    final Z v = Z.valueOf(n);
    return n > 1 && v.isSquare() && Functions.MOBIUS.i(v.sqrt()) != 0;
  }

  /** Construct the sequence. */
  public A319877() {
    super(true, p -> squareOfSquareFree(product(p)));
  }
}
