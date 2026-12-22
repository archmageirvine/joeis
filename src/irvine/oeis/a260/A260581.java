package irvine.oeis.a260;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A260581 Numbers n for which d(n+d(n)) &gt; d(n), where d(n) is the number of divisors of n.
 * @author Gregory Morse
 */
public class A260581 extends FilterSequence {

  /** Construct the sequence. */
  public A260581() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.SIGMA.z(0, n.add(Functions.SIGMA.z(0, n))).compareTo(Functions.SIGMA.z(0, n)) > 0);
  }
}
