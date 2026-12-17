package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;

/**
 * A226410 T(n,k)=Number of nondecreasing -k..k vectors of length n whose dot product with some nondecreasing -k..k vector equals n.
 * @author Gregory Morse
 */
public class A226410 extends OrderedDotProducts {

  /** Construct the sequence. */
  public A226410() {
    super(Order.INCREASING);
  }
}
