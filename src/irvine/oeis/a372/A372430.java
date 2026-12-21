package irvine.oeis.a372;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A372430 Positive integers k such that the distinct prime indices of k are a subset of the binary indices of k.
 * @author Gregory Morse
 */
public class A372430 extends FilterSequence {

  /** Construct the sequence. */
  public A372430() {
    super(1, new A000027(), n -> Arrays.stream(Jaguar.factor(n).toZArray()).allMatch(p -> n.testBit(Functions.PRIME_PI.z(p).intValueExact() - 1)));
  }
}
