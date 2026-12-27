package irvine.oeis.a135;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A135595 Number of positive solutions of the Diophantine x*p+y*q=(p+q)^3, where p=n-th prime, q=(n+1)-th prime.
 * @author Gregory Morse
 */
public class A135595 extends LambdaSequence {

  /** Construct the sequence. */
  public A135595() {
    super(1, n ->
      new Q(Functions.PRIME.z(n).add(Functions.PRIME.z(Z.valueOf(n).add(1))).square(),
        Functions.PRIME.z(n)).floor().add(new Q(Functions.PRIME.z(n).add(Functions.PRIME.z(Z.valueOf(n)
        .add(1))).square(), Functions.PRIME.z(Z.valueOf(n).add(1))).floor()).add(1));
  }
}
