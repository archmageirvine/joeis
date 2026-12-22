package irvine.oeis.a234;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A234367 Numbers such that gcd(sigma(n), n) != 1 and numerator(sigma(n)/n) &gt; n.
 * @author Gregory Morse
 */
public class A234367 extends FilterSequence {

  /** Construct the sequence. */
  public A234367() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      !Functions.GCD.z(Functions.SIGMA.z(1, n), n).equals(Z.valueOf(1)) && (new Q(Functions.SIGMA.z(1, n),
        n).num().compareTo(n) > 0));
  }
}
