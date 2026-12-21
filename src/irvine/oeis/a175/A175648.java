package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A175648 Semiprimes m such that m+4 is also semiprime.
 * @author Gregory Morse
 */
public class A175648 extends FilterSequence {

  /** Construct the sequence. */
  public A175648() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(n).equals(Z.valueOf(2)) && Functions.BIG_OMEGA.z(n
        .add(4)).equals(Z.valueOf(2)));
  }
}
