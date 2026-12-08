package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A354773 For terms of A354169 that are the sum of two distinct powers of 2, the exponent of the smaller power of 2.
 * 2.
 * @author Gregory Morse
 */
public class A354773 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A354773() {
    super(1, new FilterSequence(1, new A354169(), k -> k.bitCount() == 2),
      k -> Z.valueOf(k.getLowestSetBit()));
  }
}
