package irvine.oeis.a141;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A141730 Numbers of 0's in the rows of triangle A141727.
 * @author Gregory Morse
 */
public class A141730 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A141730() {
    super(1, new A141733(), (n, v) -> Z.valueOf(2 * n - 1 - v.bitCount()));
  }
}
