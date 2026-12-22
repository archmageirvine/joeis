package irvine.oeis.a378;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DistinctSequence;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A378677 a(n)=a(n-1) + prime(n) for n prime, and a(n)=-a(n-1) otherwise, with a(0)=0, with duplicates removed afterwards.
 * @author Gregory Morse
 */
public class A378677 extends DistinctSequence {

  /** Construct the sequence. */
  public A378677() {
    super(0, new ConstantOrderRecurrence(0, 1, 0, 0) {
      @Override
      protected Z compute(final int n) {
        return Z.valueOf(n).isProbablePrime() ? a(n - 1).add(Functions.PRIME.z(n)) : a(n - 1).negate();
      }
    });
  }
}
