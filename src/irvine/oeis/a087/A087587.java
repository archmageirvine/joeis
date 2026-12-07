package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A087587 a(n) = A087586(n)^(1/2).
 * @author Sean A. Irvine
 */
public class A087587 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A087587() {
    super(new A087586(), Z::sqrt);
  }
}
