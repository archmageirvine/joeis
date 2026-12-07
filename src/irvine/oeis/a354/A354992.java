package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A354992 Number of divisors d of n for which A344005(d) &lt; A344005(n), where A344005(n) is the smallest positive integer m such that n divides m*(m+1).
 * integer m such that n divides m*(m+1).
 * @author Gregory Morse
 */
public class A354992 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A354992() {
    super(1, new A354991(), (n, v) -> Functions.SIGMA0.z(n).subtract(v));
  }
}
