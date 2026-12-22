package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A096171 Numbers k such that k^4+1 is an odd semiprime.
 * @author Gregory Morse
 */
public class A096171 extends FilterSequence {

  /** Construct the sequence. */
  public A096171() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(2)), n -> Functions.BIG_OMEGA.z(n.pow(4).add(1)).equals(Z.valueOf(2)));
  }
}
