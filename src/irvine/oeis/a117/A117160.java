package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.a112.A112682;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A117160 Column 1 of triangle A112682; also equals row sums of A112682 (with offset).
 * @author Gregory Morse
 */
public class A117160 extends PrependSequence {

  /** Construct the sequence. */
  public A117160() {
    super(1, new RowSumSequence(new A112682()), Z.ONE);
  }
}
