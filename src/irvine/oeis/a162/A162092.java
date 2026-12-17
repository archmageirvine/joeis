package irvine.oeis.a162;

import irvine.oeis.array.OrderedSymmetricBinary;

/**
 * A162092 Number of n X n symmetric binary arrays with rows, considered as binary numbers, in strictly increasing order, and no more than 2 ones in any row.
 * @author Gregory Morse
 */
public class A162092 extends OrderedSymmetricBinary {

  /** Construct the sequence. */
  public A162092() {
    super(false, true, Rule.LIMIT, 2);
  }
}
