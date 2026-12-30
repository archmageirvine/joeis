package irvine.oeis.a105;

import irvine.math.z.Z;
import irvine.oeis.a047.A047999;
import irvine.oeis.a103.A103447;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.Product;

/**
 * A105594 Triangle read by rows: abs(A103447)*A047999 mod 2.
 * @author Gregory Morse
 */
public class A105594 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A105594() {
    super(0, new Product(new A103447(), new A047999()), t -> t.mod(Z.TWO));
  }
}
