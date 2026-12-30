package irvine.oeis.a306;

import irvine.oeis.a307.A307180;
import irvine.oeis.transform.InverseEulerTransform;

/**
 * A306827 Number of isomorphism classes of connected 2-in 2-out digraphs, allowing parallel edges but not loops.
 * @author Gregory Morse
 */
public class A306827 extends InverseEulerTransform {

  /** Construct the sequence. */
  public A306827() {
    super(1, new A307180().skip());
    super.next();
    setOffset(2);
  }
}
