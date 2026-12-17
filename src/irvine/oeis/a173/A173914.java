package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.oeis.a000.A000142;
import irvine.oeis.prime.PrimeSubsequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A173914 Primes of the form R(m!-1), where R is the digit reversal.
 * @author Georg Fischer
 */
public class A173914 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A173914() {
    super(new SimpleTransformSequence(new A000142(), f -> Functions.REVERSE.z(f.subtract(1))));
  }
}
