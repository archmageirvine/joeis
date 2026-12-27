package irvine.oeis.a348;

import irvine.math.z.Z;

/**
 * A348678 Triangle read by rows, T(n, k) = denominator([x^k] M(n, x)) where M(n,x) are the Mandelbrot-Larsen polynomials defined in A347928.
 * @author Gregory Morse
 */
public class A348678 extends A348679 {

  @Override
  public Z next() {
    return nextQ().den();
  }

  /** Construct the sequence. */
  public A348678() {
    super();
  }
}
