package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A354774 For terms of A354169 that are the sum of two distinct powers of 2, the exponent of the larger power of 2.
 * @author Gregory Morse
 */
public class A354774 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A354774() {
    super(1, new FilterSequence(1, new A354169(), k -> k.bitCount() == 2),
      k -> Z.valueOf(k.bitLength() - 1));
  }
}
