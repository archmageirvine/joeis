package irvine.oeis.a360;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A360940 Numbers k such that k / A000005(k) + k / A000010(k) is an integer.
 * @author Gregory Morse
 */
public class A360940 extends FilterSequence {

  /** Construct the sequence. */
  public A360940() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> new Q(n, Functions.SIGMA.z(0, n)).add(new Q(n, Functions.PHI.z(n))).isInteger());
  }
}
