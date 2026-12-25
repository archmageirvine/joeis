package irvine.oeis.a389;

import irvine.math.z.Z;
import irvine.oeis.gf.DilatedSeriesPowerSequence;

/**
 * A389475 G.f. A(x) satisfies A(3*x^2) = 2*x^2 + A(x)^2 - 2*A(x)^3.
 * @author Gregory Morse
 */
public class A389475 extends DilatedSeriesPowerSequence {

  /** Construct the sequence. */
  public A389475() {
    super(1, 2, 3);
  }

  @Override
  protected Z right(final int n) {
    final Z value = coefficient(n - 1, 3).multiply2();
    return (n & 1) == 1 ? value : value.add(coefficient(n / 2, 1).multiply(Z.THREE.pow(n / 2 + 1)));
  }
}
