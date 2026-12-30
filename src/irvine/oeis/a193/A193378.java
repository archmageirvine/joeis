package irvine.oeis.a193;

import irvine.math.z.Z;

/**
 * A193378 Imaginary part of g.f. C(x) that satisfies: C(x) = 1 + x*C(I*x)^2.
 * @author Gregory Morse
 */
public class A193378 extends A193377 {

  /** Construct the sequence. */
  public A193378() {
    super(2);
  }

  @Override
  public Z next() {
    return nextCoefficient().im();
  }
}
