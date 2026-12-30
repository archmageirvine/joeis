package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.a001.A001620;
import irvine.oeis.cons.DecimalExpansionFromContinuedFractionSequence;

/**
 * A308226 A continued fraction transformation of Euler-Mascheroni constant.
 * @author Gregory Morse
 */
public class A308226 extends DecimalExpansionFromContinuedFractionSequence {

  /** Construct the sequence. */
  public A308226() {
    super(0, new PrependSequence(new A001620(), Z.ZERO));
  }
}
