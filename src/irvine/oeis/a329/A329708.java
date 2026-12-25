package irvine.oeis.a329;

import java.util.stream.IntStream;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A329708 Triangle, read by rows, where the n-th row lists the (2n+1) coefficients of (1+2*x+...+(n+1)*x^n)^2.
 * @author Gregory Morse
 */
public class A329708 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A329708() {
    super(0, 0, n -> power(Polynomial.create(IntStream.rangeClosed(1, n + 1).toArray()), 2));
  }
}
