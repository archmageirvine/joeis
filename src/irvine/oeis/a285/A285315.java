package irvine.oeis.a285;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a019.A019565;

/**
 * A285315 Numbers n for which A019565(n) &lt; n.
 * @author Gregory Morse
 */
public class A285315 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A285315() {
    super(1, 0, new A019565(), (k, v) -> v.compareTo(Z.valueOf(k)) < 0);
  }
}
