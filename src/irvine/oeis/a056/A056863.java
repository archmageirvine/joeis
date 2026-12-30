package irvine.oeis.a056;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A056863 Related to triangle A056858 of number of rises in set partitions of n at a given index i.
 * @author Gregory Morse
 */
public class A056863 extends BaseTriangle {

  /** Construct the sequence. */
  public A056863() {
    super(1, 1, 0, n -> n + 2);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    // Interpret the rows as Bell coefficients for a rise at position n
    // (A056861), with alternating signs suppressed from k = 2. The sum of
    // rises and falls excludes ties. Their difference counts pairs of
    // fresh blocks, by inclusion-exclusion on the preceding n-1 positions.
    if (k == 0) {
      return Z.ONE;
    }
    if (k == 1) {
      return Z.valueOf(-n);
    }
    return Binomial.binomial(n - 1, k).multiply2().add(Binomial.binomial(n - 1, k - 1)).shiftLeft(k - 2);
  }
}
