package irvine.oeis.a190;

import java.util.function.BiPredicate;

import irvine.math.z.Z;
import irvine.oeis.cons.BinaryToDecimalExpansionSequence;
import irvine.oeis.triangle.LambdaArray;

/**
 * A190404 Decimal expansion of (1/2)(1 + Sum_{k&gt;=1} (1/2)^T(k)), where T=A000217 (triangular numbers); based on row 1 of the natural number array, A000027.
 * @author Gregory Morse
 */
public class A190404 extends BinaryToDecimalExpansionSequence {

  // The exponent f(i,j) is the antidiagonal index, starting at (1,1).
  protected A190404(final BiPredicate<Integer, Integer> include) {
    super(0, new LambdaArray(1, 1, 1, -1, (i, j) -> include.test(i, j) ? Z.ONE : Z.ZERO));
  }

  /** Construct the sequence. */
  public A190404() {
    this((i, j) -> i == 1);
  }
}
