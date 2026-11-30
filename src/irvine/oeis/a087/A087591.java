package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A087591 a(n) = A087590(n)^(1/2).
 * @author Sean A. Irvine
 */
public class A087591 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A087591() {
    super(new A087590(), Z::sqrt);
  }
}
