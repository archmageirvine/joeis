package irvine.oeis.a198;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A198436 Second term of a triple of squares in arithmetic progression, which is not a multiple of another triple in (A198384, A198385, A198386).
 * @author Gregory Morse
 */
public class A198436 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A198436() {
    super(1, new A198440(), Z::square);
  }
}
