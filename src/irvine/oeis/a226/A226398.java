package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;

/**
 * A226398 T(n,k)=Number of nondecreasing -k..k vectors of length n whose dot product with some nonincreasing -k..k vector equals n.
 * @author Gregory Morse
 */
public class A226398 extends OrderedDotProducts {

  /** Construct the sequence. */
  public A226398() {
    super(Order.DECREASING);
  }
}
