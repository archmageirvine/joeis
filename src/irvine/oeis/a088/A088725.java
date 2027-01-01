package irvine.oeis.a088;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A088725 Numbers having no divisors d&gt;1 such that also d+1 is a divisor.
 * @author Gregory Morse
 */
public class A088725 extends FilterSequence {

  /** Construct the sequence. */
  public A088725() {
    super(1, new A000027(), k -> Arrays.stream(Jaguar.factor(k).divisors()).noneMatch(d -> !d.isOne() && k.mod(d.add(1)).isZero()));
  }
}
