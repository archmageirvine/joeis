package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A124274 Nonprime numbers k that divide A124271(k) = Sum_{i=1..k} (prime(i)^k - 1) / (prime(i) - 1).
 * @author Georg Fischer
 */
public class A124274 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A124274() {
    super(1, 1, new A124271(), (k, t) -> !Z.valueOf(k).isPrime() && t.mod(k) == 0);
  }
}
