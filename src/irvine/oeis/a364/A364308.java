package irvine.oeis.a364;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A364308 Numbers k such that k, k+1 and k+2 have exactly 3 distinct prime factors.
 * @author Gregory Morse
 */
public class A364308 extends FilterSequence {

  /** Construct the sequence. */
  public A364308() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.OMEGA.z(n).equals(Z.valueOf(3)) && Functions.OMEGA.z(n
        .add(1)).equals(Z.valueOf(3)) && Functions.OMEGA.z(n.add(2)).equals(Z.valueOf(3)));
  }
}
