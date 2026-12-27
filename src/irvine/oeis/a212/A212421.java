package irvine.oeis.a212;

import irvine.oeis.a096.A096815;
import irvine.oeis.triangle.CentralTermSequence;

/**
 * A212421 Central coefficients of triangle A096815.
 * @author Gregory Morse
 */
public class A212421 extends CentralTermSequence {

  /** Construct the sequence. */
  public A212421() {
    super(0, new A096815());
  }
}
