package irvine.oeis.a162;

import irvine.oeis.array.OrderedSymmetricBinary;

/**
 * A162110 Number of n X n symmetric binary arrays with rows, considered as graycode numbers, in strictly increasing order, and no more than 2 ones in any row or column.
 * @author Gregory Morse
 */
public class A162110 extends OrderedSymmetricBinary {

  /** Construct the sequence. */
  public A162110() {
    super(true, true, Rule.LIMIT, 2);
  }
}
