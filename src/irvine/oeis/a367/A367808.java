package irvine.oeis.a367;

import irvine.oeis.a011.A011971;
import irvine.oeis.triangle.GeometricRowSumSequence;

/**
 * A367808 a(n) = Sum_{k=0..n} A011971(n, k) * 2^(n - k).
 * @author Gregory Morse
 */
public class A367808 extends GeometricRowSumSequence {

  /** Construct the sequence. */
  public A367808() {
    super(0, new A011971(), 2);
  }
}
