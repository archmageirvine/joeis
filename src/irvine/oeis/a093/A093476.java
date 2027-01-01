package irvine.oeis.a093;

import irvine.math.z.Z;
import irvine.oeis.a000.A000244;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A093476 Index of occurrence of the first 0 bit in binary representation of 3^n.
 * @author Gregory Morse
 */
public class A093476 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A093476() {
    super(2, new A000244().skip(2), n -> Z.valueOf(n.toString(2).indexOf('0') + 1));
  }
}
