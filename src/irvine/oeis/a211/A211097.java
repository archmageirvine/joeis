package irvine.oeis.a211;

import irvine.oeis.LyndonFactorSequence;

/**
 * A211097 Number of factors in Lyndon factorization of binary vectors of lengths 1, 2, 3, ...
 * @author Gregory Morse
 */
public class A211097 extends LyndonFactorSequence {

  /** Construct the sequence. */
  public A211097() {
    super(1, 2, true, false, false, Output.COUNT);
  }
}
