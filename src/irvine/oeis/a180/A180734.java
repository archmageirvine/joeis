package irvine.oeis.a180;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A180734 Numbers the absolute value of whose deficiency is a deficient number.
 * @author Gregory Morse
 */
public class A180734 extends FilterSequence {

  /** Construct the sequence. */
  public A180734() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.multiply(2).subtract(Functions.SIGMA.z(1, n)).abs().multiply(2).subtract(Functions.SIGMA.z(1, n
        .multiply(2).subtract(Functions.SIGMA.z(1, n)).abs())).compareTo(Z.valueOf(0)) > 0);
  }
}
