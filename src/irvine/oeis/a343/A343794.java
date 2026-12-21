package irvine.oeis.a343;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A343794 Numbers k &gt; 0 such that 630*k + 315 is not an abundant number (A005101).
 * @author Gregory Morse
 */
public class A343794 extends FilterSequence {

  /** Construct the sequence. */
  public A343794() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      !(Functions.SIGMA.z(1, n.multiply(630).add(315)).compareTo(n.multiply(630).add(315)
        .multiply(2)) > 0));
  }
}
