package irvine.oeis.a324;

import irvine.oeis.a003.A003965;
import irvine.oeis.base.ZeckendorfWeightSequence;

/**
 * A324905 a(n) = A007895(A003965(n)).
 * @author Gregory Morse
 */
public class A324905 extends ZeckendorfWeightSequence {

  /** Construct the sequence. */
  public A324905() {
    super(new A003965());
  }
}
