package irvine.oeis.a081;

import irvine.oeis.CatalanFixedCycles;
import irvine.oeis.LambdaSequence;

/**
 * A081158 Number of even cycles in range [A014137(2n-1)..A014138(2n-1)] of permutation A057505/A057506, with no fixed points of A057164.
 * @author Gregory Morse
 */
public class A081158 extends LambdaSequence {

  /** Construct the sequence. */
  public A081158() {
    super(0, n -> CatalanFixedCycles.free(Math.toIntExact(2 * n), false));
  }
}
