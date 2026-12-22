package irvine.oeis.a181;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A181283 Numbers n with property that (n+1)*prime(n+1)-n*prime(n) is a perfect square s^2.
 * @author Gregory Morse
 */
public class A181283 extends FilterSequence {

  /** Construct the sequence. */
  public A181283() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.add(1).multiply(Functions.PRIME.z(n.add(1))).subtract(n
        .multiply(Functions.PRIME.z(n))).isSquare());
  }
}
