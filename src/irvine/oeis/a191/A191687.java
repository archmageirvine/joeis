package irvine.oeis.a191;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A191687 Table T(n,k) = ceiling((1/2)*((k+1)^n+(1+(-1)^k)/2)) read by antidiagonals.
 * @author Gregory Morse
 */
public class A191687 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A191687() {
    super(0, 0, 0, 1, (n, k) -> (Z.valueOf(n).equals(Z.valueOf(0)) ? new Q(Z.valueOf(1)) : new Q(Z.valueOf(k).add(1).pow(n)).add(new Q(Z.NEG_ONE.pow(k).add(1), 2)).divide(2)).toZ());
  }
}
