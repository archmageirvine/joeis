package irvine.oeis.a348;

import java.util.stream.IntStream;

import irvine.math.predicate.Predicates;
import irvine.oeis.FiniteSequence;

/**
 * A348139 Three-digit numbers abc such that the quadratic equation ax^2 + bx + c = 0 has a rational root.
 * @author Georg Fischer
 */
public class A348139 extends FiniteSequence {

  /** Construct the sequence. */
  public A348139() {
    super(1, FINITE, IntStream.range(100, 1000).filter(n -> {
      final int b = n / 10 % 10;
      final int disc = b * b - 4 * (n / 100) * (n % 10);
      return disc >= 0 && Predicates.SQUARE.is(disc);
    }).toArray());
  }
}
