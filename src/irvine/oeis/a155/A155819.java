package irvine.oeis.a155;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A155819 a(n) = p(n+1)^2 + 2*p(n) + 1; p(n) is the n-th prime number and n &gt;= 1.
 * @author Gregory Morse
 */
public class A155819 extends LambdaSequence {

  /** Construct the sequence. */
  public A155819() {
    super(1, n ->
      Functions.PRIME.z(Z.valueOf(n).add(1)).square().add(Functions.PRIME.z(n).multiply(2)).add(1));
  }
}
