package irvine.oeis.a105;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A105453 Numbers k such that prime(k) + k*prime(k+1) is prime.
 * @author Gregory Morse
 */
public class A105453 extends FilterSequence {

  /** Construct the sequence. */
  public A105453() {
    super(1, new LambdaSequence(2, Z::valueOf), n ->
      Functions.PRIME.z(n).add(n.multiply(Functions.PRIME.z(n.add(1)))).isProbablePrime());
  }
}
