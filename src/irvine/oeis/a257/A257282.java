package irvine.oeis.a257;

import irvine.oeis.UnionSequence;
import irvine.oeis.a001.A001333;
import irvine.oeis.a005.A005843;

/**
 * A257282 Numbers whose square is not the sum of two consecutive nonsquares.
 * @author Gregory Morse
 */
public class A257282 extends UnionSequence {

  /** Construct the sequence. */
  public A257282() {
    super(1, new A005843(), new A001333().skip());
  }
}
