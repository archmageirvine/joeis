package irvine.oeis.a024;

import irvine.math.z.Z;
import irvine.oeis.recur.SelfConvolutionSequence;

/**
 * A024945 a(n) = Sum_{i=1..floor((n+2)/4)} a(2i-1)*a(n-2i+1), with a(1)=a(2)=1 and a(3)=2.
 * @author Sean A. Irvine
 */
public class A024945 extends SelfConvolutionSequence {

  /** Construct the sequence. */
  public A024945() {
    super(n -> (n + 2) / 4, 1, 1, 2);
  }

  protected Z a() {
    return Z.ONE;
  }

  protected Z c() {
    return Z.TWO;
  }

  @Override
  protected Z initial(final int n) {
    return n == 1 ? a() : n == 2 ? Z.ONE : c();
  }
}
