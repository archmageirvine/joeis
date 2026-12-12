package irvine.oeis.a238;

import java.util.stream.IntStream;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A238672
 * @author Gregory Morse
 */
public class A238672 extends FilterSequence {

  /** Construct the sequence. */
  public A238672() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(10).square().add(10))
      && IntStream.range(1, 10).noneMatch(j -> ExactPrimePredicate.is(k.add(j).square().add(j))));
  }
}
