package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.HankelTransformSequence;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A368025 Array read by ascending antidiagonals: A(n,k) is the determinant of the n-th order Hankel matrix of Catalan numbers M(n) whose generic element is given by M(i,j) = A000108(i+j+k) with i,j = 0, ..., n-1.
 * @author Gregory Morse
 */
public class A368025 extends LambdaTriangle {

  /** Construct the sequence. */
  public A368025() {
    super(0, (n, k) -> new HankelTransformSequence(0, new LambdaSequence(0,
            j -> Functions.CATALAN.z(j + k)), n - k).next());
  }
}
