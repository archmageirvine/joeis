package irvine.oeis.a145;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A145192 Integers n for which Omega(6n-1)&gt;2 and Omega(6n+1)&gt;2.
 * @author Gregory Morse
 */
public class A145192 extends FilterSequence {

  /** Construct the sequence. */
  public A145192() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (Functions.BIG_OMEGA.z(n.multiply(6).add(1))
        .compareTo(Z.valueOf(2)) > 0) && (Functions.BIG_OMEGA.z(n.multiply(6).subtract(1))
        .compareTo(Z.valueOf(2)) > 0));
  }
}
