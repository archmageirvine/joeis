package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;

/**
 * A226422 T(n,k)=Number of nondecreasing -k..k vectors of length n whose dot product with some lexicographically greater or equal nondecreasing -k..k vector equals n.
 * @author Gregory Morse
 */
public class A226422 extends OrderedDotProducts {

  /** Construct the sequence. */
  public A226422() {
    super(Order.LEXICOGRAPHIC);
  }
}
