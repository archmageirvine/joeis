package irvine.oeis.a322;

import irvine.oeis.PartialSumSequence;

/**
 * A322526 Number of integer partitions of n whose product of parts is a squarefree number.
 * @author Gregory Morse
 */
public class A322526 extends PartialSumSequence {

  /** Construct the sequence. */
  public A322526() {
    super(new A322530());
  }
}
