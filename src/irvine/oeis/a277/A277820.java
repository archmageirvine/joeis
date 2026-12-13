package irvine.oeis.a277;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.oeis.a001.A001317;
import irvine.oeis.a065.A065621;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.LambdaArray;

/**
 * A277820 Square array: A(r,1) = A065621(r); for c &gt; 1, A(r,c) = A048724(A(r,c-1)), read by descending antidiagonals as A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), etc.
 * @author Gregory Morse
 */
public class A277820 extends LambdaArray {

  private static final A065621 MULTIPLIERS = new A065621();
  private A277820(final MemorySequence powers) {
    super(1, 1, 1, -1, (n, k) -> BinaryPolynomial.multiply(MULTIPLIERS.a(n), powers.a(k - 1L)));
  }

  /** Construct the sequence. */
  public A277820() {
    this(MemorySequence.cachedSequence(new A001317()));
  }
}
