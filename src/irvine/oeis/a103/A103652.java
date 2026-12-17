package irvine.oeis.a103;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A103652 Three-digit numbers with nonincreasing decimal digits such that the first digit modulo the second digit equals the third digit.
 * @author Georg Fischer
 */
public class A103652 extends FiniteSequence {

  /** Construct the sequence. */
  public A103652() {
    super(1, FINITE, IntStream.range(100, 1000).filter(n -> {
      final int b = n / 10 % 10;
      return b != 0 && n / 100 >= b && (n / 100) % b == n % 10;
    }).toArray());
  }
}
