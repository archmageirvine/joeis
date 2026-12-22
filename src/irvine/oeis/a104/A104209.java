package irvine.oeis.a104;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A104209 Number of labeled directed multigraphs with n arrows and no vertex of degree 0.
 * @author Gregory Morse
 */
public class A104209 extends LambdaSequence {

  /** Construct the sequence. */
  public A104209() {
    super(0, n ->
      Integers.SINGLETON.sum(0, Z.TWO.multiply(n).longValueExact(), k -> Integers.SINGLETON.sum(0, k,
        j -> Z.valueOf(-1).pow(Z.valueOf(k).subtract(j)).multiply(Functions.BINOMIAL.z(Z.valueOf(k),
        Z.valueOf(j))).multiply(Functions.BINOMIAL.z(Z.valueOf(j).pow(2).add(n).subtract(1),
        Z.valueOf(n))))));
  }
}
