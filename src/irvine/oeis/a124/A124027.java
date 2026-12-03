package irvine.oeis.a124;

import irvine.oeis.PrependSequence;
import irvine.oeis.a097.A097610;

/**
 * A124027 Coefficients of Chaitin's polynomials for counting S-expressions.
 * @author Gregory Morse
 */
public class A124027 extends PrependSequence {

  /** Construct the sequence. */
  public A124027() {
    // The rows for p(0,x)=0 and p(1,x)=x precede the Motzkin
    // polynomial rows p(n+2,x). The exponent counts horizontal steps.
    super(1, new A097610(), 0, 0, 1);
  }
}
