package irvine.oeis.a020;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.oeis.FiniteSequence;

/**
 * A020490 Numbers k such that phi(k) &lt;= sigma_0(k).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A020490 extends FiniteSequence {

  /** Construct the sequence. */
  public A020490() {
    // The prime-power ratios tau/phi decrease with the exponent.
    // Only 2 can give a ratio above 1 (at most 2), so n divides 8*9*5.
    super(1, FINITE, IntStream.rangeClosed(1, 8 * 9 * 5).filter(n -> Functions.SIGMA0.i(n) >= Functions.PHI.i(n)).toArray());
  }
}
