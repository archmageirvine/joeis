package irvine.oeis.a237;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a038.A038374;
import irvine.oeis.a087.A087117;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A237883 Numbers k such that LR0(k) &lt; LR1(k), where LR0(k) = A087117(k) is the length of the longest run of zeros in the binary representation of k, LR1(k) = A038374(k) is the length of the longest run of ones.
 * @author Gregory Morse
 */
public class A237883 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A237883() {
    super(0, new MultiTransformSequence(0, MultiTransformSequence.SUB, "", new PrependSequence(new A038374(), Z.ZERO), new A087117()), k -> k.signum() > 0);
  }
}
