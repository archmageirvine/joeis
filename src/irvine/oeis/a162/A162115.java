package irvine.oeis.a162;

import irvine.oeis.array.OrderedSymmetricBinary;

/**
 * A162115 Number of n X n symmetric binary arrays with rows, considered as graycode numbers, in strictly increasing order, and no more than 7 ones in any row or column.
 * @author Gregory Morse
 */
public class A162115 extends OrderedSymmetricBinary {

  /** Construct the sequence. */
  public A162115() {
    super(true, true, Rule.LIMIT, 7);
  }
}
