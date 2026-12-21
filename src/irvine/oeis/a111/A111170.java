package irvine.oeis.a111;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A111170 Semiprimes S such that 3*S + 1 is also a semiprime.
 * @author Gregory Morse
 */
public class A111170 extends FilterSequence {

  /** Construct the sequence. */
  public A111170() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(n).equals(Z.valueOf(2)) && Functions.BIG_OMEGA.z(n.multiply(3)
        .add(1)).equals(Z.valueOf(2)));
  }
}
