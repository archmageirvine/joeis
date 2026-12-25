package irvine.oeis.a175;

import irvine.math.BinarySubwords;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002808;

/**
 * A175349 a(n) is the smallest positive integer that, when written in binary, contains the binary representations of both the n-th prime and the n-th composite as (possibly overlapping) substrings.
 * @author Gregory Morse
 */
public class A175349 extends Sequence1 {

  /** Construct the sequence. */
  public A175349() {
    super();
  }

  private final A002808 mComposite = new A002808();
  private long mN = 0;

  @Override
  public Z next() {
    return BinarySubwords.smallestContainingBoth(Functions.PRIME.z(++mN), mComposite.next());
  }
}
