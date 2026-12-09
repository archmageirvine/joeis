package irvine.oeis.a218;

import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a213.A213709;

/**
 * A218600 Partial sums of A213709.
 * @author Gregory Morse
 */
public class A218600 extends PartialSumSequence {

  /** Construct the sequence. */
  public A218600() {
    super(0, new PrependSequence(new A213709(), Z.ZERO));
  }
}
