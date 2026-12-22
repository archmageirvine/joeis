package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A356744 Numbers k such that both k and k+2 have exactly 8 divisors.
 * @author Gregory Morse
 */
public class A356744 extends FilterSequence {

  /** Construct the sequence. */
  public A356744() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.SIGMA.z(0, n).equals(Z.valueOf(8)) && Functions.SIGMA.z(0, n.add(2)).equals(Z.valueOf(8)));
  }
}
