package irvine.oeis.a134;

import irvine.oeis.a111.A111636;
import irvine.oeis.a117.A117270;

/**
 * A134530 Matrix log of triangle A111636, where A111636(n,k) = (2^k)^(n-k)*C(n,k) for n&gt;=k&gt;=0.
 * @author Gregory Morse
 */
public class A134530 extends A117270 {

  /** Construct the sequence. */
  public A134530() {
    super(new A111636());
  }
}
