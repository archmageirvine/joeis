package irvine.oeis.a238;

import java.util.stream.IntStream;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A238667
 * @author Gregory Morse
 */
public class A238667 extends FilterSequence {

  /** Construct the sequence. */
  public A238667() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(5).square().add(5))
      && IntStream.range(1, 5).noneMatch(j -> ExactPrimePredicate.is(k.add(j).square().add(j))));
  }
}
