package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.a324.A324699;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A306719 Lexicographically earliest sequence containing 2 and all positive integers n such that the prime indices of n - 1 already belong to the sequence.
 * @author Gregory Morse
 */
public class A306719 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A306719() {
    super(1, new A324699(), k -> k.add(Z.ONE));
  }
}
