package irvine.oeis.a081;

import irvine.oeis.CatalanFixedCycles;
import irvine.oeis.LambdaSequence;

/**
 * A081162 Number of even cycles in range [A014137(n-1)..A014138(n-1)] of permutation A057505/A057506, with two fixed-points of A057163.
 * @author Gregory Morse
 */
public class A081162 extends LambdaSequence {

  /** Construct the sequence. */
  public A081162() {
    this(false);
  }

  /**
   * Choose the index progression.
   * @param odd whether to restrict to odd indices
   */
  protected A081162(final boolean odd) {
    super(0, n -> CatalanFixedCycles.binaryPair(Math.toIntExact(odd ? 2 * n + 1 : n)));
  }
}
