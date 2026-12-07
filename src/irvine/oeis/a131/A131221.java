package irvine.oeis.a131;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a087.A087559;

/**
 * A131221 Fixed points of the permutation A087559.
 * @author Gregory Morse
 */
public class A131221 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A131221() {
    super(1, 1, new A087559(), (n, v) -> v.equals(Z.valueOf(n)));
  }
}
