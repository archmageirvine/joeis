package irvine.oeis.a009;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A009529 Sin(tanh(x)*tan(x))/2 = Sum a(n)*x^(4*n+2)/(4*n+2)!.
 * @author Sean A. Irvine
 */
public class A009529 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A009529() {
    super(0, 2, 4, "(sin((tanh(x)*tan(x))))/2");
  }
}
