package irvine.oeis.a141;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A141732 Numbers of 0's in the rows of triangle A141728.
 * @author Gregory Morse
 */
public class A141732 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A141732() {
    super(1, new A141734(), (n, v) -> Z.valueOf(2 * n - 1 - v.bitCount()));
  }
}
