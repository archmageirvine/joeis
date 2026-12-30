package irvine.oeis.a278;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A278512 Inverse permutation to A278511.
 * @author Gregory Morse
 */
public class A278512 extends LambdaSequence {

  /** Construct the sequence. */
  public A278512() {
    super(1, n -> {
      // The permutation prepends 1 to the array A278511.
      if (n == 1) {
        return Z.ONE;
      }
      final long[] pos = A278528.position(n);
      return A278528.rank(pos[0], pos[1] - (pos[0] == 1 ? 1 : 0)).add(1);
    });
  }
}
