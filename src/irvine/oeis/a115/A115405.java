package irvine.oeis.a115;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A115405 Numbers n such that n^k is deficient for all k&gt;0.
 * @author Gregory Morse
 */
public class A115405 extends FilterSequence {

  /** Construct the sequence. */
  public A115405() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PHI.z(n).multiply(2).compareTo(n) >= 0);
  }
}
