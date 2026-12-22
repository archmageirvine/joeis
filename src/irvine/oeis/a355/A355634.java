package irvine.oeis.a355;

import irvine.oeis.triangle.SubstringDivisorTriangle;

/**
 * A355634 Irregular triangle T(n, k), n &gt; 0, k = 1..A093640(n), read by rows; the n-th row contains in ascending order the divisors of n whose binary expansions appear as substrings in the binary expansion of n.
 * @author Gregory Morse
 */
public class A355634 extends SubstringDivisorTriangle {

  /** Construct the sequence. */
  public A355634() {
    super(2);
  }
}
