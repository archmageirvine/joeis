package irvine.oeis.a233;

import irvine.oeis.RecordPositionSequence;

/**
 * A233282 Positions of records in partial LCM-products (A233287) of Fibonacci entry points (A001177).
 * @author Gregory Morse
 */
public class A233282 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A233282() {
    super(1, new A233287(), 1, false);
  }
}
