package irvine.oeis.a111;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A111616 n divided by the third upper diagonal of the array in A111615.
 * @author Gregory Morse
 */
public class A111616 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A111616() {
    super(1, new A111615(), (n, v) -> Z.valueOf(n).divide(v));
  }
}
