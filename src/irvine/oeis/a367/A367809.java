package irvine.oeis.a367;

import irvine.oeis.a011.A011971;
import irvine.oeis.triangle.GeometricRowSumSequence;

/**
 * A367809 a(n) = Sum_{k=0..n} A011971(n, k) * (-2)^(n - k).
 * @author Gregory Morse
 */
public class A367809 extends GeometricRowSumSequence {

  /** Construct the sequence. */
  public A367809() {
    super(0, new A011971(), -2);
  }
}
