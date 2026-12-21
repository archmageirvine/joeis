package irvine.oeis.a102;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A102467 Positive integers k such that d(k) &lt;&gt; Omega(k) + omega(k), where d = A000005, Omega = A001222 and omega = A001221.
 * @author Gregory Morse
 */
public class A102467 extends FilterSequence {

  /** Construct the sequence. */
  public A102467() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      !Functions.SIGMA.z(0, n).equals(Functions.BIG_OMEGA.z(n).add(Functions.OMEGA.z(n))));
  }
}
