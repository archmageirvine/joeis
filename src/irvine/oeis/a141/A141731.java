package irvine.oeis.a141;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A141731 Numbers of 1's in the rows of triangle A141728.
 * @author Gregory Morse
 */
public class A141731 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A141731() {
    super(1, new A141734(), (n, v) -> Z.valueOf(v.bitCount()));
  }
}
