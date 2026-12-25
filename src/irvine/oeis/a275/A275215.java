package irvine.oeis.a275;

import java.util.stream.IntStream;

import irvine.math.z.Z;
import irvine.oeis.CatalanQPolynomials;
import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A275215 Triangle read by rows, coefficients of the q-Narayana numbers.
 * @author Gregory Morse
 */
public class A275215 extends PolynomialNumeratorRows {

  private static Z[] row(final int n) {
    return IntStream.range(0, n).mapToObj(k -> CatalanQPolynomials.narayana(n, k))
      .flatMap(p -> p.stream()).toArray(Z[]::new);
  }

  /** Construct the sequence. */
  public A275215() {
    super(1, 1, A275215::row);
  }
}
