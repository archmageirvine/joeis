package irvine.oeis.a231;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A231876 Numbers k such that omega(k)^2 (cf. A001221) divides k.
 * @author Gregory Morse
 */
public class A231876 extends FilterSequence {

  /** Construct the sequence. */
  public A231876() {
    super(1, new LambdaSequence(2, Z::valueOf), n -> n.mod(Functions.OMEGA.z(n).pow(2)).equals(Z.valueOf(0)));
  }
}
