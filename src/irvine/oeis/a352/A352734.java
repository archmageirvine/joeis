package irvine.oeis.a352;

import irvine.oeis.RecordSequence;
import irvine.oeis.a204.A204217;

/**
 * A352734 Records of the total number of parts in all partitions of a positive integer into consecutive parts.
 * @author Gregory Morse
 */
public class A352734 extends RecordSequence {

  /** Construct the sequence. */
  public A352734() {
    super(new A204217());
  }
}
