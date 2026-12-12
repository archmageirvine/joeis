package irvine.oeis.a394;

import irvine.math.partition.PrimeIndexOrder;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A394093 Greatest 0-based partial alternating sum of the prime indices of n.
 * @author Gregory Morse
 */
public class A394093 extends LambdaSequence {

  /** Construct the sequence. */
  public A394093() {
    super(1, n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(Z.valueOf(n));
      return p.maximumPartialAlternating();
    });
  }
}
