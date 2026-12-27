package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.a336.A336817;
import irvine.oeis.transform.BinaryStreamTransform;

/**
 * A337013 Prime numbers arising in A336817.
 * @author Gregory Morse
 */
public class A337013 extends BinaryStreamTransform {

  /** Construct the sequence. */
  public A337013() {
    super(1, new A336817(), false, Z::xor, x -> x);
  }
}
