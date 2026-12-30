package irvine.oeis.a233;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A233775 Number of vertices in the n-th row of the Sierpinski gasket (cf. A047999).
 * @author Gregory Morse
 */
public class A233775 extends LambdaSequence {

  /** Construct the sequence. */
  public A233775() {
    super(0, n -> n == 0 ? Z.ONE : Z.valueOf(Long.lowestOneBit(n) + 1L).shiftLeft(Long.bitCount(n) - 1));
  }
}
