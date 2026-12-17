package irvine.oeis.a162;

import irvine.oeis.array.OrderedSymmetricBinary;

/**
 * A162097 Number of n X n symmetric binary arrays with rows, considered as binary numbers, in strictly increasing order, and no more than 7 ones in any row.
 * @author Gregory Morse
 */
public class A162097 extends OrderedSymmetricBinary {

  /** Construct the sequence. */
  public A162097() {
    super(false, true, Rule.LIMIT, 7);
  }
}
