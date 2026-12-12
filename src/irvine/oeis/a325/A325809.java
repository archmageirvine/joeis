package irvine.oeis.a325;

import irvine.oeis.DivisorSetPartitions;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A325809 Let k = A228058(n). a(n) is the number of ways to partition the divisors of k into complementary subsets x and y so that the (k-Sum(x)) and (k-Sum(y)) are coprime.
 * @author Gregory Morse
 */
public class A325809 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A325809() {
    super(new A228058(), n -> DivisorSetPartitions.coprime(n.longValueExact(), true));
  }
}
