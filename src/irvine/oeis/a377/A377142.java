package irvine.oeis.a377;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A377142 Numbers m such that phi(2*m-1)/2 = phi(2*m) - 1, where phi = A000010.
 * @author Gregory Morse
 */
public class A377142 extends FilterSequence {

  /** Construct the sequence. */
  public A377142() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      new Q(Functions.PHI.z(n.multiply(2).subtract(1)), 2).equals(new Q(Functions.PHI.z(n.multiply(2))
        .subtract(1))));
  }
}
