package irvine.oeis.a367;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.NonnegativeCombinations;

/**
 * A367222 Number of subsets of {1..n} whose cardinality can be written as a nonnegative linear combination of the elements.
 * @author Gregory Morse
 */
public class A367222 extends LambdaSequence {

  /** Construct the sequence. */
  public A367222() {
    super(0, n -> Z.ONE.shiftLeft(n).subtract(Integers.SINGLETON.sum(1, n,
      k -> NonnegativeCombinations.avoiding(Math.toIntExact(k), Math.toIntExact(n), Math.toIntExact(k)))));
  }
}
