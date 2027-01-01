package irvine.oeis.a165;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A165451 Sum of factorial of digits is prime.
 * @author Gregory Morse
 */
public class A165451 extends FilterSequence {

  /** Construct the sequence. */
  public A165451() {
    super(1, new A000027(), n -> {
      Z sum = Z.ZERO;
      for (final char c : n.toString().toCharArray()) {
        sum = sum.add(Functions.FACTORIAL.z(c - '0'));
      }
      return sum.isProbablePrime();
    });
  }
}
