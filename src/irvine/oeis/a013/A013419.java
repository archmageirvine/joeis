package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013419 E.g.f.: cos(arcsin(x)-arcsinh(x))=1-40/6!*x^6-108000/10!*x^10+246400/12!*x^12...
 * @author Sean A. Irvine
 */
public class A013419 extends EgfSequence {

  /** Construct the sequence. */
  public A013419() {
    super(0, 2, "cos((asin(x)-asinh(x)))");
  }
}
