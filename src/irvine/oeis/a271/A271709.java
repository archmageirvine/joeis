package irvine.oeis.a271;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A271709 Table T(n,k) = 2^n + 2^k read by antidiagonals.
 * @author Gregory Morse
 */
public class A271709 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A271709() {
    super(0, 0, 0, 1, (n, k) -> Z.ONE.shiftLeft(n).add(Z.ONE.shiftLeft(k)));
  }
}
