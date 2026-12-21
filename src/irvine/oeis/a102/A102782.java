package irvine.oeis.a102;

import irvine.math.z.Z;
import irvine.oeis.a046.A046413;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A102782 Repunit semiprimes.
 * @author Gregory Morse
 */
public class A102782 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A102782() {
    super(1, new A046413(), k -> Z.TEN.pow(k).subtract(1).divide(9));
  }
}
