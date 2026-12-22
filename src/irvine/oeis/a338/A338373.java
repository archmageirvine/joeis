package irvine.oeis.a338;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A338373 Numbers k such that bigomega(2*k + 1) &gt;= 4.
 * @author Gregory Morse
 */
public class A338373 extends FilterSequence {

  /** Construct the sequence. */
  public A338373() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.BIG_OMEGA.z(n.multiply(2).add(1)).compareTo(Z.valueOf(4)) >= 0);
  }
}
