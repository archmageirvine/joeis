package irvine.oeis.a263;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A263579 Numbers n such that n and Fibonacci(n) have no common digits.
 * @author Gregory Morse
 */
public class A263579 extends FilterSequence {

  /** Construct the sequence. */
  public A263579() {
    super(0, new A000027(), k -> {
      final String s = k.toString();
      return Functions.FIBONACCI.z(k).toString().chars().noneMatch(d -> s.indexOf(d) >= 0);
    });
  }
}
