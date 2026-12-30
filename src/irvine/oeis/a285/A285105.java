package irvine.oeis.a285;

import irvine.math.z.Z;
import irvine.oeis.a068.A068052;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A285105 Number of even terms on row n of A053632.
 * @author Gregory Morse
 */
public class A285105 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A285105() {
    super(0, new A068052(), (n, v) -> Z.valueOf(v.bitLength() - v.bitCount()));
  }
}
