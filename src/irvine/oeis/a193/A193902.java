package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193902 Triangular array:  the self-fusion of (p(n,x)), where p(n,x)=2x*p(n-1,x)+1, p(0,x)=1.
 * @author Gregory Morse
 */
public class A193902 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193902() {
    super((n, k) -> Z.ONE.shiftLeft(k));
  }
}
