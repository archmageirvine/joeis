package irvine.oeis.a388;

import irvine.factor.util.PrimeShiftFactors;
import irvine.math.q.Q;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.PrimeShiftArray;

/**
 * A388990 Square array A(n,k) = A388992(A388981(n, k)), read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A388990 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A388990() {
    super(1, false, MemorySequence.cachedSequence(new A388984())::a, new PrimeShiftFactors(false), f -> new Q(f.product().subtract(f.core()), f.sigma().subtract(f.core()).subtract(f.product())).den());
  }
}
