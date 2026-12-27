package irvine.oeis.a352;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a204.A204217;

/**
 * A352733 Least number k such that the total number of parts in all partitions of k into consecutive parts is a record.
 * @author Gregory Morse
 */
public class A352733 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A352733() {
    super(new A204217(), 1);
  }
}
