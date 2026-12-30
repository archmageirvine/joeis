package irvine.oeis.a296;

import irvine.oeis.LyndonFactorSequence;
import irvine.oeis.a000.A000002;

/**
 * A296659 Length of the final word in the standard Lyndon word factorization of the first n terms of A000002.
 * @author Gregory Morse
 */
public class A296659 extends LyndonFactorSequence {

  /** Construct the sequence. */
  public A296659() {
    super(1, new A000002(), false, false, Output.LAST);
  }
}
