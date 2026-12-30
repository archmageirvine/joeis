package irvine.oeis.a331;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a034.A034836;

/**
 * A331075 a(n) = Sum_{k = 1..n} [u_3(k)*u_3(n+1-k)], where u_3 = A034836.
 * @author Gregory Morse
 */
public class A331075 extends PrependSequence {

  /** Construct the sequence. */
  public A331075() {
    super(0, new ConvolutionSequence(1, new A034836()), 0);
  }
}
