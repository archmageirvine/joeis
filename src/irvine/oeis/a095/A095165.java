package irvine.oeis.a095;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A095165 n divided by A095163(n).
 * @author Gregory Morse
 */
public class A095165 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A095165() {
    super(1, new A095163(), (n, v) -> Z.valueOf(n).divide(v));
  }
}
