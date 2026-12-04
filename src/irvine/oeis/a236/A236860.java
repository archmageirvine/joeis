package irvine.oeis.a236;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.polynomial.BinaryPolynomial;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A236860 After 0 and 1, numbers k all of whose prime divisors encode an irreducible polynomial over GF(2) (are terms of A091206).
 * terms of A091206).
 * @author Gregory Morse
 */
public class A236860 extends FilterSequence {

  /** Construct the sequence. */
  public A236860() {
    super(1, new A001477(), n -> n.isZero() || Arrays.stream(Jaguar.factor(n).toZArray()).allMatch(BinaryPolynomial::isIrreducible));
  }
}
