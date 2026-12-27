package irvine.oeis.a343;

import irvine.oeis.a109.A109449;
import irvine.oeis.triangle.TriangleAntidiagonalSumSequence;

/**
 * A343845 a(n) = Sum_{k=0..floor(n/2)} A109449(n-k, k).
 * @author Gregory Morse
 */
public class A343845 extends TriangleAntidiagonalSumSequence {

  /** Construct the sequence. */
  public A343845() {
    super(0, new A109449());
  }
}
