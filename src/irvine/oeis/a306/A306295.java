package irvine.oeis.a306;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A306295 Maximum number of coalescent histories among non-matching pairs consisting of a caterpillar gene tree and a caterpillar species tree with n+2 leaves.
 * @author Gregory Morse
 */
public class A306295 extends LambdaSequence {

  /** Construct the sequence. */
  public A306295() {
    super(1, n -> Functions.CATALAN.z(n + 1).subtract(Functions.CATALAN.z((n + 1) / 2).multiply(Functions.CATALAN.z((n + 2) / 2))));
  }
}
