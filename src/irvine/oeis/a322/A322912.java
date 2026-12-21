package irvine.oeis.a322;

import irvine.oeis.PartialSumSequence;

/**
 * A322912 Number of integer partitions of n whose parts are all powers of the same squarefree number.
 * @author Gregory Morse
 */
public class A322912 extends PartialSumSequence {

  /** Construct the sequence. */
  public A322912() {
    super(0, new A322968());
  }
}
