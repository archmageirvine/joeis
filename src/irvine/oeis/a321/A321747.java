package irvine.oeis.a321;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a008.A008480;
import irvine.oeis.a056.A056239;

/**
 * A321747 Sum of coefficients of elementary symmetric functions in the monomial symmetric function of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A321747 extends LambdaSequence {

  /** Construct the sequence. */
  public A321747() {
    this(DirectSequence.create(new A008480()), DirectSequence.create(new A056239()));
  }

  private A321747(final DirectSequence a008480, final DirectSequence a056239) {
    super(1, n ->
      Z.valueOf(-1).pow(a056239.a(Z.valueOf(n)).subtract(Functions.BIG_OMEGA.z(n)))
        .multiply(a008480.a(Z.valueOf(n))));
  }
}
