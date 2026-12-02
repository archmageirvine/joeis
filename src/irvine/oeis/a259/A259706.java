package irvine.oeis.a259;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A259706 a(n) = Sum_{k=0..floor((n-2)^2/4)} k * A259707(n,k).
 * @author Gregory Morse
 */
public class A259706 extends LambdaSequence {

  /** Construct the sequence. */
  public A259706() {
    super(1, n -> Functions.FACTORIAL.z((long) n - 1L).multiply(new Q(Z.valueOf(n).subtract(2).pow(2L), Z.valueOf(4)).floor()).divide(3));
  }
}
