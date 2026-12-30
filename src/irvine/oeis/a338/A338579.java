package irvine.oeis.a338;

import irvine.math.z.Z;
import irvine.oeis.a273.A273672;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A338579 Triangle T(D,N) read by rows, 1 &lt;= N &lt; D &gt;= 2, where T(D,N) is the position of the fraction N/D in the Farey tree (or Stern-Brocot subtree) A007305/A007306.
 * @author Gregory Morse
 */
public class A338579 extends LambdaTriangle {

  /** Construct the sequence. */
  public A338579() {
    super(2, 2, 1, (d, n) -> A273672.position(Z.valueOf(n), Z.valueOf(d - n)).add(1));
  }
}
