package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013403 arcsinh(arcsin(x)-tan(x))=-1/3!*x^3-7/5!*x^5-47/7!*x^7+3369/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013403 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013403() {
    super(0, 3, 2, "asinh((asin(x)-tan(x)))");
  }
}
