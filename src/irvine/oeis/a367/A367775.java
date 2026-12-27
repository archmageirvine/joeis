package irvine.oeis.a367;

import irvine.oeis.a011.A011971;
import irvine.oeis.triangle.GeometricRowSumSequence;

/**
 * A367775 a(n) = Sum_{k=0..n} (-1)^(n - k) * A011971(n, k).
 * @author Gregory Morse
 */
public class A367775 extends GeometricRowSumSequence {

  /** Construct the sequence. */
  public A367775() {
    super(0, new A011971(), -1);
  }
}
