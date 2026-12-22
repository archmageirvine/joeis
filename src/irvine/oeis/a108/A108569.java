package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A108569 Numbers n such that phi(n) = phi(n + phi(n)).
 * @author Gregory Morse
 */
public class A108569 extends FilterSequence {

  /** Construct the sequence. */
  public A108569() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PHI.z(n).equals(Functions.PHI.z(n.add(Functions.PHI.z(n)))));
  }
}
