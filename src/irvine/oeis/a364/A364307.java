package irvine.oeis.a364;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A364307 Numbers k such that k, k+1 and k+2 have exactly 2 distinct prime factors.
 * @author Gregory Morse
 */
public class A364307 extends FilterSequence {

  /** Construct the sequence. */
  public A364307() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.OMEGA.z(n).equals(Z.valueOf(2)) && Functions.OMEGA.z(n
        .add(1)).equals(Z.valueOf(2)) && Functions.OMEGA.z(n.add(2)).equals(Z.valueOf(2)));
  }
}
