package irvine.oeis.a209;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A209938 Number of groups of order prime(n)^5 with nontrivial unramified Brauer groups.
 * @author Gregory Morse
 */
public class A209938 extends LambdaSequence {

  /** Construct the sequence. */
  public A209938() {
    super(3, n ->
      Functions.GCD.z(Functions.PRIME.z(n).subtract(1), Z.FOUR).add(Functions.GCD.z(Functions.PRIME.z(n)
        .subtract(1), Z.THREE)).add(1));
  }
}
