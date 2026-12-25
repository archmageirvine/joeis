package irvine.oeis.a122;

import irvine.oeis.PermutationCycleCounter;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A122974 Triangle T(n,k), the number of permutations on n elements that have no cycles of length k.
 * @author Gregory Morse
 */
public class A122974 extends LambdaTriangle {

  /** Construct the sequence. */
  public A122974() {
    super(1, 1, 1, PermutationCycleCounter::withoutLength);
  }
}
