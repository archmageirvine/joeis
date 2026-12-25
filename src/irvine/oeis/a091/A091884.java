package irvine.oeis.a091;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A091884 Triangle of numbers defined by Knuth.
 * @author Gregory Morse
 */
public class A091884 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A091884() {
    super(0, 0, 0, (n, k) -> Integers.SINGLETON.sum(0, k, j -> Z.NEG_ONE.pow(j).multiply(Z.valueOf(n - j).pow(n))));
  }
}
