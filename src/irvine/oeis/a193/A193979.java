package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFission;

/**
 * A193979 Triangular array:  the self-fission of (p(n,x)), where p(n,x)=x*p(n-1,x)+n, with p(0,x)=1.
 * @author Gregory Morse
 */
public class A193979 extends PolynomialFission {

  /** Construct the sequence. */
  public A193979() {
    super((n, k) -> Z.valueOf(Math.max(1, n - k)));
  }
}
