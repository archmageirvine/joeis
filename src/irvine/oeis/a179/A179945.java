package irvine.oeis.a179;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a175.A175727;

/**
 * A179945 Numbers n such that both A000203(n)-n-1 and A000203(n)-2*n-1 are prime numbers, and sigma(n)-2*n-1 &gt; 5.
 * @author Gregory Morse
 */
public class A179945 extends FilterSequence {

  /** Construct the sequence. */
  public A179945() {
    super(1, new A175727(), n -> Functions.SIGMA1.z(n).subtract(n.multiply2()).compareTo(6) > 0);
  }
}
