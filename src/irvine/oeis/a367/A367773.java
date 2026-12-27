package irvine.oeis.a367;

import irvine.oeis.a363.A363914;
import irvine.oeis.triangle.GeometricRowSumSequence;

/**
 * A367773 a(n) = Sum_{k=0..n} A363914(n, k)*(-2)^(n - k).
 * @author Gregory Morse
 */
public class A367773 extends GeometricRowSumSequence {

  /** Construct the sequence. */
  public A367773() {
    super(0, new A363914(), -2);
  }
}
