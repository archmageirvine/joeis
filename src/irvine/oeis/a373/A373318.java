package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A373318 Numerator of the asymptotic density of numbers that are unitarily divided by n.
 * @author Gregory Morse
 */
public class A373318 extends LambdaSequence {

  /** Construct the sequence. */
  public A373318() {
    super(1, n -> new Q(Functions.PHI.z(n), Z.valueOf(n).square()).num());
  }
}
