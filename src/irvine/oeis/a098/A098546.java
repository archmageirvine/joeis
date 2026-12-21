package irvine.oeis.a098;

import irvine.math.Comparators;
import irvine.math.z.Binomial;
import irvine.oeis.OrderedPartitionProfile;
import java.util.Arrays;

/**
 * A098546 Irregular triangle T(n,k) = binomial(n,m) where m is the number of parts in the k-th partition of n listed in Abramowitz and Stegun order, read by rows, 1 &lt;= k &lt;= A000041(n).
 * @author Gregory Morse
 */
public class A098546 extends OrderedPartitionProfile {

  /** Construct the sequence. */
  public A098546() {
    super(0, Comparators.ABRAHAM_STEGUN, false, p -> Binomial.binomial(Arrays.stream(p).sum(), p.length));
  }
}
