package irvine.oeis.a226;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A226381 Numbers n such that the distance from n to the next prime is the same as the distance from n^2 to the next prime.
 * @author Gregory Morse
 */
public class A226381 extends FilterSequence {

  /** Construct the sequence. */
  public A226381() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.NEXT_PRIME.z(n).subtract(n).equals(Functions.NEXT_PRIME.z(n.square()).subtract(n.square())));
  }
}
