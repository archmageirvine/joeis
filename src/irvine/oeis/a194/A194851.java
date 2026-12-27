package irvine.oeis.a194;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A194851 List of the 14 blocks in the Reed-Muller version of the Steiner System S(3,4,8) written as decimal numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A194851 extends FiniteSequence {

  /** Construct the sequence. */
  public A194851() {
    super(1, FINITE, new Z[0]);
    // Supports of nonconstant affine functions on the binary 3-cube.
    final BitSet blocks = new BitSet();
    for (int mask = 1; mask < 8; ++mask) {
      int block = 0;
      for (int k = 0; k < 8; ++k) {
        if ((Integer.bitCount(k & mask) & 1) != 0) {
          block |= 1 << k;
        }
      }
      blocks.set(block);
      blocks.set(block ^ 255);
    }
    blocks.stream().forEach(n -> add(Z.valueOf(n)));
  }
}
