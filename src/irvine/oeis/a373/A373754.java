package irvine.oeis.a373;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a205.A205497;

/**
 * A373754 a(n) = A205497(2*n, n - 1). The central coefficients of the Eulerian zig-zag polynomials.
 * @author Gregory Morse
 */
public class A373754 extends LambdaSequence {

  /** Construct the sequence. */
  public A373754() {
    super(0, n -> new A205497().a(2 * n, Math.max(0, n - 1)));
  }
}
