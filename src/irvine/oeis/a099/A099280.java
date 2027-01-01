package irvine.oeis.a099;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A099280 2^n-th palindromic number.
 * @author Gregory Morse
 */
public class A099280 extends LambdaSequence {

  /** Construct the sequence. */
  public A099280() {
    super(0, n -> {
      Z k = Z.ONE.shiftLeft(n).subtract(1);
      Z first = Z.ONE;
      while (k.compareTo(first.multiply(18)) >= 0) {
        k = k.subtract(first.multiply(18));
        first = first.multiply(10);
      }
      final Z block = first.multiply(9);
      final boolean even = k.compareTo(block) >= 0;
      final String s = first.add(even ? k.subtract(block) : k).toString();
      return new Z(s + new StringBuilder(s.substring(0, s.length() - (even ? 0 : 1))).reverse());
    });
  }
}
