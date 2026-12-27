package irvine.oeis.a265;

import irvine.math.z.Z;
import irvine.oeis.gf.QuadraticReversion;

/**
 * A265941 G.f. A(x) satisfies: A(x) = A(A(x)^2) / (x - x^2).
 * @author Gregory Morse
 */
public class A265941 extends QuadraticReversion {

  private int mN = 0;

  /** Construct the sequence. */
  public A265941() {
    super(1);
  }

  @Override
  public Z next() {
    return inverseCoefficient(++mN);
  }
}
