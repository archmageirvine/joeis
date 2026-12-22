package irvine.oeis.a192;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A192854 Places n where tau(n) + tau(n+2) = tau(2*n+2).
 * @author Gregory Morse
 */
public class A192854 extends FilterSequence {

  /** Construct the sequence. */
  public A192854() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.SIGMA.z(0, n).add(Functions.SIGMA.z(0, n.add(2))).equals(Functions.SIGMA.z(0, n
        .multiply(2).add(2))));
  }
}
