package irvine.oeis.a194;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A194460 a(n) is the number of basic ideals in the standard Borel subalgebra of the untwisted affine Lie algebra sl_n.
 * @author Gregory Morse
 */
public class A194460 extends LambdaSequence {

  /** Construct the sequence. */
  public A194460() {
    super(1, n ->
      Z.valueOf(n).add(2).multiply(Functions.BINOMIAL.z(Z.TWO.multiply(n).subtract(1), Z.valueOf(n)
        .subtract(1))).subtract(Z.TWO.pow(Z.TWO.multiply(n).subtract(1))));
  }
}
