package irvine.oeis.a108;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A108556 Triangle, read by rows, where row n equals the inverse binomial transform of the crystal ball sequence for D_n lattice.
 * for D_n lattice.
 * @author Gregory Morse
 */
public class A108556 extends LambdaTriangle {

  /** Construct the sequence. */
  public A108556() {
    super(0, (n, k) -> Integers.SINGLETON.sum(0, k,
        j -> Binomial.binomial(n - j, k - j).multiply(A108553.numerator(n, j))));
  }
}
