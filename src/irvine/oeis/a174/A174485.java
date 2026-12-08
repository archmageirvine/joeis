package irvine.oeis.a174;

import irvine.oeis.triangle.IterationTransformTriangle;

/**
 * A174485 Triangle of numerators T(n,k) in the matrix {T(n,k)/(n-k)!,n&gt;=k&gt;=0} that transforms diagonals of the array (A174480) of coefficients in successive iterations of x*exp(x).
 * the array (A174480) of coefficients in successive iterations of x*exp(x).
 * @author Gregory Morse
 */
public class A174485 extends IterationTransformTriangle {

  /** Construct the sequence. */
  public A174485() {
    super(0, Mode.EXPONENTIAL, null);
  }
}
