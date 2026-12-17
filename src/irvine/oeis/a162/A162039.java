package irvine.oeis.a162;

import irvine.oeis.array.OrderedSymmetricBinary;

/**
 * A162039 Number of n X n symmetric binary arrays with rows, considered as binary numbers, in nondecreasing order, and no more than 5 ones in any row.
 * @author Gregory Morse
 */
public class A162039 extends OrderedSymmetricBinary {

  /** Construct the sequence. */
  public A162039() {
    super(false, false, Rule.LIMIT, 5);
  }
}
