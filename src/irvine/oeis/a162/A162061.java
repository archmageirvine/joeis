package irvine.oeis.a162;

import irvine.oeis.array.OrderedSymmetricBinary;

/**
 * A162061 Number of n X n symmetric binary arrays with rows, considered as graycode numbers, in nondecreasing order, and no more than 6 ones in any row or column.
 * @author Gregory Morse
 */
public class A162061 extends OrderedSymmetricBinary {

  /** Construct the sequence. */
  public A162061() {
    super(true, false, Rule.LIMIT, 6);
  }
}
