package irvine.oeis.a355;

import irvine.oeis.triangle.SubstringDivisorTriangle;

/**
 * A355632 Irregular triangle T(n, k), n &gt; 0, k = 1..A121041(n), read by rows; the n-th row contains in ascending order the divisors of n whose decimal expansions appear as substrings in the decimal expansion of n.
 * @author Gregory Morse
 */
public class A355632 extends SubstringDivisorTriangle {

  /** Construct the sequence. */
  public A355632() {
    super(10);
  }
}
