package irvine.oeis.a192;

import irvine.oeis.a179.A179325;
import irvine.oeis.transform.EulerTransform;

/**
 * A192637 G.f. A(x) satisfies: A(x) = exp( Sum_{n&gt;=1} B(x^n)/n ) where B(x) = Series_Reversion(x/A(x)) = g.f. of A179325.
 * @author Gregory Morse
 */
public class A192637 extends EulerTransform {

  /** Construct the sequence. */
  public A192637() {
    super(0, new A179325(), 1);
  }
}
