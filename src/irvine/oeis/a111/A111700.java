package irvine.oeis.a111;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A111700 Number of integers between p(n) and p(n+1) which are coprime to (p(n+1)-p(n)), where p(n) is the n-th prime.
 * @author Gregory Morse
 */
public class A111700 extends LambdaSequence {

  /** Construct the sequence. */
  public A111700() {
    super(1, n ->
      Functions.PHI.z(Functions.PRIME.z(Z.valueOf(n).add(1)).subtract(Functions.PRIME.z(n))).subtract(1));
  }
}
