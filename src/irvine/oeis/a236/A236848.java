package irvine.oeis.a236;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.polynomial.BinaryPolynomial;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A236848 Numbers that have at least one prime divisor encoding a reducible polynomial in ring GF(2)[X]; multiples of terms of A091209.
 * of terms of A091209.
 * @author Gregory Morse
 */
public class A236848 extends FilterSequence {

  /** Construct the sequence. */
  public A236848() {
    super(1, new A000027(), n -> Arrays.stream(Jaguar.factor(n).toZArray()).anyMatch(p -> !BinaryPolynomial.isIrreducible(p)));
  }
}
