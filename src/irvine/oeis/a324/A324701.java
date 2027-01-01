package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A324701 Lexicographically earliest sequence containing 1 and all positive integers n such that the prime indices of n - 1 already belong to the sequence.
 * @author Gregory Morse
 */
public class A324701 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A324701() {
    super(1, new A324700(), k -> k.add(Z.ONE));
  }
}
