package irvine.oeis.a260;

import irvine.oeis.a318.A318144;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A260845 a(n) = Sum_{k=0..n} (-1)^k*P(n,k)*k!, where P(n,k) is the number of partitions of n into k parts.
 * @author Gregory Morse
 */
public class A260845 extends RowSumSequence {

  /** Construct the sequence. */
  public A260845() {
    super(0, new A318144());
  }
}
