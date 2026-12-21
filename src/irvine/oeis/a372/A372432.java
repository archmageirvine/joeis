package irvine.oeis.a372;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A372432 Positive integers k such that the prime indices of k are not disjoint from the binary indices of k.
 * @author Gregory Morse
 */
public class A372432 extends FilterSequence {

  /** Construct the sequence. */
  public A372432() {
    super(1, new A000027(), n -> Arrays.stream(Jaguar.factor(n).toZArray()).anyMatch(p -> n.testBit(Functions.PRIME_PI.z(p).intValueExact() - 1)));
  }
}
