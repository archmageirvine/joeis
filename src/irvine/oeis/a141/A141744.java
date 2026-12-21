package irvine.oeis.a141;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A141744 Numbers of 1's in the rows of triangle A141743.
 * @author Gregory Morse
 */
public class A141744 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A141744() {
    super(0, new A141746(), (n, v) -> Z.valueOf(v.bitCount()));
  }
}
