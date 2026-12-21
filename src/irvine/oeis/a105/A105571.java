package irvine.oeis.a105;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A105571 Numbers m such that m - 2 and m + 2 are semiprimes.
 * @author Gregory Morse
 */
public class A105571 extends FilterSequence {

  /** Construct the sequence. */
  public A105571() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(n.add(2)).equals(Z.valueOf(2)) && Functions.BIG_OMEGA.z(n
        .subtract(2)).equals(Z.valueOf(2)));
  }
}
