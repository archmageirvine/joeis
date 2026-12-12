package irvine.oeis.a324;

import irvine.oeis.a113.A113175;
import irvine.oeis.base.ZeckendorfWeightSequence;

/**
 * A324907 a(n) = A007895(A113175(n)).
 * @author Gregory Morse
 */
public class A324907 extends ZeckendorfWeightSequence {

  /** Construct the sequence. */
  public A324907() {
    super(new A113175());
  }
}
