package irvine.oeis.a376;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A376338 Numbers k such that phi(k)/2 - 1 = phi(k + 1) where phi = A000010.
 * @author Gregory Morse
 */
public class A376338 extends FilterSequence {

  /** Construct the sequence. */
  public A376338() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      new Q(Functions.PHI.z(n), 2).subtract(1).equals(new Q(Functions.PHI.z(n.add(1)))));
  }
}
