package irvine.oeis.a081;

import irvine.oeis.CatalanFixedCycles;
import irvine.oeis.LambdaSequence;

/**
 * A081159 Number of even cycles in range [A014137(2n)..A014138(2n)] of permutation A057505/A057506, with no fixed points of either A057163 or A057164.
 * @author Gregory Morse
 */
public class A081159 extends LambdaSequence {

  /** Construct the sequence. */
  public A081159() {
    super(0, n -> CatalanFixedCycles.free(Math.toIntExact(2 * n + 1), false));
  }
}
