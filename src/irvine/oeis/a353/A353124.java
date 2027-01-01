package irvine.oeis.a353;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a049.A049820;

/**
 * A353124 Numbers k which have a record number of non-divisors &lt; k (i.e., A049820(k)).
 * @author Gregory Morse
 */
public class A353124 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A353124() {
    super(1, 1, new A049820());
  }
}
