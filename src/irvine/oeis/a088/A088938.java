package irvine.oeis.a088;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A088938 Occurrences of 2's in A088936.
 * @author Gregory Morse
 */
public class A088938 extends LambdaSequence {

  /** Construct the sequence. */
  public A088938() {
    super(1, n -> new Q(Z.valueOf(2)).add(new Q(1, 2).multiply(Integers.SINGLETON.sum(1, Z.valueOf(n).subtract(1).longValueExact(), k -> Integers.SINGLETON.sum(0, k, i -> Functions.FACTORIAL.z(i))))).toZ());
  }
}
