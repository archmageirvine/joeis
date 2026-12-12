package irvine.oeis.a324;

import irvine.oeis.base.ZeckendorfWeightSequence;

/**
 * A324901 a(n) = A007895(A324900(n)).
 * @author Gregory Morse
 */
public class A324901 extends ZeckendorfWeightSequence {

  /** Construct the sequence. */
  public A324901() {
    super(new A324900());
  }
}
