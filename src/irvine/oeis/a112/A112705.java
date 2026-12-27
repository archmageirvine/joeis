package irvine.oeis.a112;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A112705 Triangle built from partial sums of Catalan numbers A000108 multiplied by powers.
 * @author Gregory Morse
 */
public class A112705 extends LambdaTriangle {

  /** Construct the sequence. */
  public A112705() {
    super(0, (n, k) -> Integers.SINGLETON.sum(0, n - k, i -> Functions.CATALAN.z(i).multiply(Z.valueOf(k).pow(i))));
  }
}
