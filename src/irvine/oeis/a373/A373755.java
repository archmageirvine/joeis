package irvine.oeis.a373;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a205.A205497;

/**
 * A373755 a(n) = A205497(n, floor((n - 1) / 2)). The middle coefficients of the Eulerian zig-zag polynomials.
 * @author Gregory Morse
 */
public class A373755 extends LambdaSequence {

  /** Construct the sequence. */
  public A373755() {
    super(0, n -> new A205497().a(n, Math.max(0, (n - 1) / 2)));
  }
}
