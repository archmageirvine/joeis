package irvine.oeis.a328;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A328410 Smallest m such that (Z/mZ)* = C_2 X C_(2n), or 0 if no such m exists, where (Z/mZ)* is the multiplicative group of integers modulo m.
 * @author Gregory Morse
 */
public class A328410 extends LambdaSequence {

  /** Construct the sequence. */
  public A328410() {
    super(1, n -> {
      final TreeSet<Z> values = A328412.solutions(Z.valueOf(n));
      return values.isEmpty() ? Z.ZERO : values.first();
    });
  }
}
