package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.PartialProductSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a003.A003309;

/**
 * A376237 Ludic factorials: product of the first n ludic numbers A003309.
 * @author Gregory Morse
 */
public class A376237 extends PrependSequence {

  /** Construct the sequence. */
  public A376237() {
    super(0, new PartialProductSequence(1, new A003309()), Z.ONE);
  }
}
