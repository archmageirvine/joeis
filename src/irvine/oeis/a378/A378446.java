package irvine.oeis.a378;

import irvine.oeis.DivisorBisection;
import irvine.oeis.DivisorBisection.Kind;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.InverseMobiusTransformSequence;

/**
 * A378446 Inverse M\u00f6bius transform of A083206, where A083206(n) is the number of ways of partitioning the divisors of n into two disjoint sets with equal sum.
 * @author Gregory Morse
 */
public class A378446 extends InverseMobiusTransformSequence {

  /** Construct the sequence. */
  public A378446() {
    super(1, new LambdaSequence(1, n -> DivisorBisection.count(n, Kind.ORDINARY)), 0);
    super.next();
  }
}
