package irvine.oeis.a244;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A244723 Nonprimes n such that, mu(n) = mu(phi(n)).
 * @author Gregory Morse
 */
public class A244723 extends FilterSequence {

  /** Construct the sequence. */
  public A244723() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (!n.isProbablePrime()) && Functions.MOBIUS.z(Functions.PHI.z(n)).equals(Functions.MOBIUS.z(n)));
  }
}
