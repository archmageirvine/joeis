package irvine.oeis.a268;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A268186 Numbers n such that n^2 + 2, n^2 - 2, n + 2 and n - 2 are all semiprimes.
 * @author Gregory Morse
 */
public class A268186 extends FilterSequence {

  /** Construct the sequence. */
  public A268186() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(n.pow(2).add(2)).equals(Z.valueOf(2)) && Functions.BIG_OMEGA.z(n.pow(2)
        .subtract(2)).equals(Z.valueOf(2)) && Functions.BIG_OMEGA.z(n
        .add(2)).equals(Z.valueOf(2)) && Functions.BIG_OMEGA.z(n.subtract(2)).equals(Z.valueOf(2)));
  }
}
