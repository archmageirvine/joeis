package irvine.oeis.a081;

import irvine.oeis.CatalanFixedCycles;
import irvine.oeis.LambdaSequence;

/**
 * A081153 Number of odd cycles in range [A014137(n-1)..A014138(n-1)] of permutation A057505/A057506, with no fixed points of either A057163 or A057164.
 * @author Gregory Morse
 */
public class A081153 extends LambdaSequence {

  /** Construct the sequence. */
  public A081153() {
    super(0, n -> CatalanFixedCycles.free(Math.toIntExact(n), true));
  }
}
