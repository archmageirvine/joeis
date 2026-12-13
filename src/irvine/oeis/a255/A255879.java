package irvine.oeis.a255;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a256.A256188;

/**
 * A255879 Partial sums of A256188.
 * @author Gregory Morse
 */
public class A255879 extends PartialSumSequence {

  /** Construct the sequence. */
  public A255879() {
    super(1, new A256188());
  }
}
