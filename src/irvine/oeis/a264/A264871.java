package irvine.oeis.a264;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A264871 Array read by antidiagonals: T(n,m) = (1+2^n)^m; n,m&gt;=0.
 * @author Gregory Morse
 */
public class A264871 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A264871() {
    super(0, 0, 0, -1, (n, m) -> Z.ONE.shiftLeft(n).add(1).pow(m));
  }
}
