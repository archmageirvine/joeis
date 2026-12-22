package irvine.oeis.a275;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A275246 Sequence of pairwise relatively prime numbers of class P_3 (see comment).
 * @author Gregory Morse
 */
public class A275246 extends LambdaSequence {

  /** Construct the sequence. */
  public A275246() {
    super(1, n ->
      Z.valueOf(n).equals(Z.ONE) ? Z.EIGHT : Functions.PRIME.z(Z.TWO.multiply(n).subtract(2))
        .multiply(Functions.PRIME.z(Z.TWO.multiply(n).subtract(1))));
  }
}
