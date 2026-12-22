package irvine.oeis.a226;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A226104 Numbers k such that phi(k)+3 divides k+3.
 * @author Gregory Morse
 */
public class A226104 extends FilterSequence {

  /** Construct the sequence. */
  public A226104() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> new Q(n.add(3), Functions.PHI.z(n).add(3)).isInteger());
  }
}
