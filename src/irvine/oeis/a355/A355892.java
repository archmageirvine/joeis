package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.a354.A354169;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A355892 a(n) = binary expansion of A354169(n).
 * @author Gregory Morse
 */
public class A355892 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A355892() {
    super(0, new A354169(), k -> new Z(k.toString(2)));
  }
}
