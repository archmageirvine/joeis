package irvine.oeis.a118;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A118691 Semiprimes for which the digital root is also a semiprime.
 * @author Gregory Morse
 */
public class A118691 extends FilterSequence {

  /** Construct the sequence. */
  public A118691() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(n).equals(Z.valueOf(2)) && Functions.BIG_OMEGA.z(n.subtract(1)
        .mod(Z.valueOf(9)).add(1)).equals(Z.valueOf(2)));
  }
}
