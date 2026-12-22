package irvine.oeis.a233;

import irvine.oeis.RecordSequence;

/**
 * A233283 Record values in partial LCM-products (A233287) of Fibonacci entry points (A001177).
 * @author Gregory Morse
 */
public class A233283 extends RecordSequence {

  /** Construct the sequence. */
  public A233283() {
    super(1, new A233287(), false);
  }
}
