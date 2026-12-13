package irvine.oeis.a266;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A266196 Inverse permutation to A266195.
 * @author Gregory Morse
 */
public class A266196 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A266196() {
    // Every power of two is compatible with every value, so each power
    // eventually occurs. After it, the rule takes the least unused label.
    super(1, new A266195(), Z.ONE);
  }
}
