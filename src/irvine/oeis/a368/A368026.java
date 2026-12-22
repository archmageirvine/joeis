package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.oeis.transform.HankelPermanentSequence;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A368026 Array read by ascending antidiagonals: A(n, k) is the permanent of the n-th order Hankel matrix of Catalan numbers M(n) whose generic element is given by M(i,j) = A000108(i+j+k) with i,j = 0, ..., n-1.
 * @author Gregory Morse
 */
public class A368026 extends LambdaTriangle {

  /** Construct the sequence. */
  public A368026() {
    super(0, (n, k) -> HankelPermanentSequence.permanent(n - k, j -> Functions.CATALAN.z(j + k)));
  }
}
