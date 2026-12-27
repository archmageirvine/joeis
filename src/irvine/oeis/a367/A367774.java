package irvine.oeis.a367;

import irvine.oeis.a363.A363914;
import irvine.oeis.triangle.GeometricRowSumSequence;

/**
 * A367774 a(n) = Sum_{k=0..n} A363914(n, k)*2^(n - k).
 * @author Gregory Morse
 */
public class A367774 extends GeometricRowSumSequence {

  /** Construct the sequence. */
  public A367774() {
    super(0, new A363914(), 2);
  }
}
