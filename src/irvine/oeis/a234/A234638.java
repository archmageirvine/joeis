package irvine.oeis.a234;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A234638 Numbers n for which sigma(sigma(n)) is odd.
 * @author Gregory Morse
 */
public class A234638 extends FilterSequence {

  /** Construct the sequence. */
  public A234638() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(1, Functions.SIGMA.z(1, n)).isOdd());
  }
}
