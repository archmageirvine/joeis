package irvine.oeis.a156;

import irvine.math.z.Z;

/**
 * A156908 G.f.: A(x) = 1 + x*exp( Sum_{k&gt;=1} [A(3^k*x) - 1]^k/k ).
 * @author Gregory Morse
 */
public class A156908 extends A156907 {

  /** Construct the sequence. */
  public A156908() {
    super(Z.THREE);
  }
}
