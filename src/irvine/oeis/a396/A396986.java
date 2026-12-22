package irvine.oeis.a396;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A396986 The number of n-colorings of the vertices of the truncated cuboctahedron up to rotation.
 * @author Gregory Morse
 */
public class A396986 extends LambdaSequence {

  /** Construct the sequence. */
  public A396986() {
    super(0, n -> {
      final Q value = new Q(Z.valueOf(n).pow(12).multiply(Z.valueOf(n).pow(36).add(Z.valueOf(n).pow(12).multiply(9))
        .add(Z.valueOf(n).pow(4).multiply(8)).add(6)), 24);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
