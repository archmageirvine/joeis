package irvine.oeis.a162;

import irvine.oeis.array.OrderedSymmetricBinary;

/**
 * A162062 Number of n X n symmetric binary arrays with rows, considered as graycode numbers, in nondecreasing order, and no more than 7 ones in any row or column.
 * @author Gregory Morse
 */
public class A162062 extends OrderedSymmetricBinary {

  /** Construct the sequence. */
  public A162062() {
    super(true, false, Rule.LIMIT, 7);
  }
}
