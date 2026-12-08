package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a005.A005940;

/**
 * A356450 Positions of numbers m = A005940(n+1) such that m &lt; n.
 * @author Gregory Morse
 */
public class A356450 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A356450() {
    super(1, 0, new A005940(), (k, v) -> v.compareTo(Z.valueOf(k)) < 0);
  }
}
