package irvine.oeis.a331;

import irvine.oeis.HalfConvolutionSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a034.A034836;

/**
 * A331076 a(n) = Sum_{k = 1..ceiling(n/2)} [u_3(k)*u_3(n+1-k)], where u_3 = A034836.
 * @author Gregory Morse
 */
public class A331076 extends PrependSequence {

  /** Construct the sequence. */
  public A331076() {
    super(0, new HalfConvolutionSequence(1, new PrependSequence(0, new A034836(), 0)), 0);
  }
}
