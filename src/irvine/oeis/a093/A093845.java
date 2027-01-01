package irvine.oeis.a093;

import irvine.oeis.a110.A110500;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A093845 Row sums in A093844.
 * @author Gregory Morse
 */
public class A093845 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A093845() {
    super(1, new A110500(), (n, v) -> v.pow(n));
  }
}
