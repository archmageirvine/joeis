package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A324703 Lexicographically earliest sequence containing 3 and all positive integers n such that the prime indices of n - 1 already belong to the sequence.
 * @author Gregory Morse
 */
public class A324703 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A324703() {
    super(1, new A324702(), k -> k.add(Z.ONE));
  }
}
