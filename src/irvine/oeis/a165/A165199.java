package irvine.oeis.a165;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A165199 a(n) is obtained by flipping every second bit in the binary representation of n starting at the second- most significant bit and on downwards.
 * @author Gregory Morse
 */
public class A165199 extends CachedSequence {

  /** Construct the sequence. */
  public A165199() {
    super(0, n -> n.xor(Z.ONE.shiftLeft(n.bitLength()).divide(3)));
  }
}
