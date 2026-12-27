package irvine.oeis.a175;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a018.A018252;

/**
 * A175967 Lexicographically earliest sequence with first differences as increasing sequence of nonprimes A018252.
 * @author Gregory Morse
 */
public class A175967 extends PartialSumSequence {

  /** Construct the sequence. */
  public A175967() {
    super(1, new PrependSequence(1, new A018252(), 1L));
  }
}
