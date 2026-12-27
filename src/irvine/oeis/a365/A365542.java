package irvine.oeis.a365;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.NonnegativeCombinations;

/**
 * A365542 Number of subsets of {1..n-1} that can be linearly combined using nonnegative coefficients to obtain n.
 * @author Gregory Morse
 */
public class A365542 extends LambdaSequence {

  /** Construct the sequence. */
  public A365542() {
    super(1, n -> Z.ONE.shiftLeft(n - 1).subtract(NonnegativeCombinations.avoiding(Math.toIntExact(n), Math.toIntExact(n - 1), -1)));
  }
}
