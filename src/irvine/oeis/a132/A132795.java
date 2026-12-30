package irvine.oeis.a132;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A132795 Triangle of Gely numbers, read by rows.
 * @author Gregory Morse
 */
public class A132795 extends LambdaTriangle {

  /** Construct the sequence. */
  public A132795() {
    super(0, (n, k) -> Integers.SINGLETON.sum(0, k, j -> Binomial.binomial(n + 1, j).multiply(Z.NEG_ONE.pow(j))
      .multiply(Integers.SINGLETON.sum(0, n, m -> Z.valueOf(k - j).pow(m)))));
  }
}
