package irvine.oeis.a162;

import irvine.oeis.array.OrderedSymmetricBinary;

/**
 * A162064 Number of n X n symmetric binary arrays with rows, considered as graycode numbers, in nondecreasing order, and no more than 9 ones in any row or column.
 * @author Gregory Morse
 */
public class A162064 extends OrderedSymmetricBinary {

  /** Construct the sequence. */
  public A162064() {
    super(true, false, Rule.LIMIT, 9);
  }
}
