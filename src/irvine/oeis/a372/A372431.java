package irvine.oeis.a372;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A372431 Positive integers k such that the prime indices of k are disjoint from the binary indices of k.
 * @author Gregory Morse
 */
public class A372431 extends FilterSequence {

  /** Construct the sequence. */
  public A372431() {
    super(1, new A000027(), n -> Arrays.stream(Jaguar.factor(n).toZArray()).noneMatch(p -> n.testBit(Functions.PRIME_PI.z(p).intValueExact() - 1)));
  }
}
