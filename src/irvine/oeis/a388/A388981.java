package irvine.oeis.a388;

import irvine.factor.util.FactorSequence;
import irvine.factor.util.PrimeShiftFactors;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.PrimeShiftArray;

/**
 * A388981 Square array A(n,k), read by descending antidiagonals, where A(1, k) = A388984(k), and for n &gt; 1, A(n, k) = A003961(A(n-1), k).
 * @author Gregory Morse
 */
public class A388981 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A388981() {
    super(1, false, MemorySequence.cachedSequence(new A388984())::a, new PrimeShiftFactors(false), FactorSequence::product);
  }
}
