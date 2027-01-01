package irvine.oeis.a338;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A338556 Products of three prime numbers of even index.
 * @author Gregory Morse
 */
public class A338556 extends FilterSequence {

  /** Construct the sequence. */
  public A338556() {
    super(1, new A000027(), k -> Functions.BIG_OMEGA.i(k) == 3 && Arrays.stream(Jaguar.factor(k).toZArray()).allMatch(p -> Functions.PRIME_PI.z(p).isEven()));
  }
}
