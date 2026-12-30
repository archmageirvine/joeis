package irvine.oeis.a266;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A266161 Hamming weights of A266089.
 * @author Gregory Morse
 */
public class A266161 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A266161() {
    super(0, new A266089(), k -> Z.valueOf(k.bitCount()));
  }
}
