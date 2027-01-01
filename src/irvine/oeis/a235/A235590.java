package irvine.oeis.a235;

import irvine.oeis.a162.A162439;
import irvine.oeis.a233.A233564;

/**
 * A235590 Sum of parts of the form 10...0 with nonnegative number of zeros in binary representation of positive c-squarefree numbers (A233564) as the corresponding powers of 2.
 * @author Gregory Morse
 */
public class A235590 extends A162439 {

  /** Construct the sequence. */
  public A235590() {
    super(1, new A233564().skip());
  }
}
