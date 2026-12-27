package irvine.oeis.a182;

import irvine.math.z.Z;
import irvine.oeis.a027.A027750;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A182628 Triangle T(n,k) read by rows in which row n lists the number of digits of the binary expansion of the divisors of n.
 * @author Gregory Morse
 */
public class A182628 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A182628() {
    super(1, new A027750(), d -> Z.valueOf(d.bitLength()));
  }
}
