package irvine.oeis.a141;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A141745 Numbers of 0's in the rows of triangle A141743.
 * @author Gregory Morse
 */
public class A141745 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A141745() {
    super(0, new A141746(), (n, v) -> Z.valueOf(2 * n + 1 - v.bitCount()));
  }
}
