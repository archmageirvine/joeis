package irvine.oeis.a254;

import irvine.oeis.a064.A064989;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A254053 Square array: A(row,col) = 2^(row-1) * ((2*A249745(col))-1) = A064216(A254051(row,col)), read by antidiagonals A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ...
 * @author Gregory Morse
 */
public class A254053 extends SimpleTransformSequence {

  private static final A064989 A064989 = new A064989();

  /** Construct the sequence. */
  public A254053() {
    super(1, new A254051(), t -> A064989.a(t.multiply2().subtract(1)));
  }
}
