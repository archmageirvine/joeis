package irvine.oeis.a081;

import irvine.oeis.CatalanFixedCycles;
import irvine.oeis.LambdaSequence;

/**
 * A081155 Number of odd cycles in range [A014137(n-1)..A014138(n-1)] of permutation A057505/A057506, with fixed-points of both A057163 and A057164.
 * @author Gregory Morse
 */
public class A081155 extends LambdaSequence {

  /** Construct the sequence. */
  public A081155() {
    this(false);
  }

  /**
   * Choose the index progression.
   * @param odd whether to restrict to odd indices
   */
  protected A081155(final boolean odd) {
    super(0, n -> CatalanFixedCycles.mixed(Math.toIntExact(odd ? 2 * n + 1 : n)));
  }
}
