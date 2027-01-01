package irvine.oeis.a225;

import irvine.oeis.a001.A001477;

/**
 * A225646 a(n) = lcm(n,p1,p2,...,pk) for such a partition of n which maximizes this value among all partitions {p1+p2+...pk} of n.
 * @author Gregory Morse
 */
public class A225646 extends A225627 {

  /** Construct the sequence. */
  public A225646() {
    super(new A001477());
  }
}
