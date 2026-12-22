package irvine.oeis.a144;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A144922 Numbers k such that k*sigma_2(k)/sigma_1(k) is an integer.
 * @author Gregory Morse
 */
public class A144922 extends FilterSequence {

  /** Construct the sequence. */
  public A144922() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> new Q(n.multiply(Functions.SIGMA.z(2, n)), Functions.SIGMA.z(1, n)).isInteger());
  }
}
