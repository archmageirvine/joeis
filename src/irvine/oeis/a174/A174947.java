package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A174947 Triangle read by rows: T(n,k) = (prime(n)+1) mod prime(k).
 * @author Gregory Morse
 */
public class A174947 extends LambdaTriangle {

  /** Construct the sequence. */
  public A174947() {
    super(1, 1, 1, (n, k) -> Z.valueOf((Functions.PRIME.l(n) + 1) % Functions.PRIME.l(k)));
  }
}
