package irvine.oeis.a384;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A384500 Numbers k such that the parity of k and omega(k) are not equal.
 * @author Gregory Morse
 */
public class A384500 extends FilterSequence {

  /** Construct the sequence. */
  public A384500() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.subtract(Functions.OMEGA.z(n)).isOdd());
  }
}
