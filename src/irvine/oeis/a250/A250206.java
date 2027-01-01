package irvine.oeis.a250;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A250206 Least base b &gt; 1 such that b^A000010(n) = 1 (mod n^2).
 * @author Gregory Morse
 */
public class A250206 extends LambdaSequence {

  /** Construct the sequence. */
  public A250206() {
    super(1, n -> {
      final Z phi = Functions.PHI.z(n);
      final Z mod = Z.valueOf(n).square();
      Z b = Z.TWO;
      while (n > 1 && !b.modPow(phi, mod).isOne()) {
        b = b.add(1);
      }
      return b;
    });
  }
}
