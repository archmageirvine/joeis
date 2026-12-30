package irvine.oeis.a332;

import irvine.math.z.Z;

/**
 * A332537 Denominators of coefficients in a series for the first Stieltjes constant gamma_1.
 * @author Gregory Morse
 */
public class A332537 extends A332536 {

  /** Construct the sequence. */
  public A332537() {
    super(0);
  }

  @Override
  public Z next() {
    return nextCoefficient().den();
  }
}
