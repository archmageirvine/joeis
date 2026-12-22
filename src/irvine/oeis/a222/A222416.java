package irvine.oeis.a222;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a008.A008475;

/**
 * A222416 If n = Product (p_j^k_j) then a(n) = Sum (p_j^k_j) (a(1) = 1 by convention).
 * @author Gregory Morse
 */
public class A222416 extends LambdaSequence {

  /** Construct the sequence. */
  public A222416() {
    this(DirectSequence.create(new A008475()));
  }

  private A222416(final DirectSequence a008475) {
    super(1, n -> Z.ONE.equals(Z.valueOf(n)) ? Z.valueOf(n) : a008475.a(Z.valueOf(n)));
  }
}
