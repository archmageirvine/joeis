package irvine.oeis.a236;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.polynomial.BinaryPolynomial;
import irvine.oeis.FilterSequence;

/**
 * A236849 Numbers that occur as results of remultiplication (GF(2)[X] -&gt; N) of some number and have at least one prime divisor encoding a reducible polynomial in ring GF(2)[X].
 * prime divisor encoding a reducible polynomial in ring GF(2)[X].
 * @author Gregory Morse
 */
public class A236849 extends FilterSequence {

  /** Construct the sequence. */
  public A236849() {
    super(1, new A236842(),
      n -> !n.isZero() && Arrays.stream(Jaguar.factor(n).toZArray()).anyMatch(p -> !BinaryPolynomial.isIrreducible(p)));
  }
}
