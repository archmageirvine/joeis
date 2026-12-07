package irvine.oeis.a294;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A294881 Number of proper divisors of n that are irreducible when their binary expansion is interpreted as polynomial over GF(2).
 * polynomial over GF(2).
 * @author Gregory Morse
 */
public class A294881 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A294881() {
    super(1, new A000027(), n -> Z.valueOf(Arrays.stream(Jaguar.factor(n).divisors()).filter(d -> !d.equals(n) && BinaryPolynomial.isIrreducible(d)).count()));
  }
}
