package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A087589 a(n) = A087588(n)^(1/2).
 * @author Sean A. Irvine
 */
public class A087589 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A087589() {
    super(new A087588(), Z::sqrt);
  }
}
