package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A402825 Number of possible permutations of a Face-Turning Octahedron (FTO) of size n.
 * @author Gregory Morse
 */
public class A402825 extends LambdaSequence {

  /** Construct the sequence. */
  public A402825() {
    super(1, n -> {
      if (n == 1) {
        return Z.ONE;
      }
      final int d = n % 3 == 0 ? 0 : 1;
      return Z.valueOf(960).multiply(d == 0 ? 1 : 144).multiply(Z.valueOf(239500800).pow(n - 2))
        .multiply(Z.valueOf(369600).pow(2 * ((n * n - 3 * n + 3 - d) / 3)));
    });
  }
}
