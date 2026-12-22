package irvine.oeis.a236;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a002.A002024;
import irvine.oeis.a002.A002260;

/**
 * A236347 Manhattan distances between n and 2*n in a left-aligned triangle with next M natural numbers in row M: 1, 2 3, 4 5 6, 7 8 9 10, etc.
 * @author Gregory Morse
 */
public class A236347 extends LambdaSequence {

  /** Construct the sequence. */
  public A236347() {
    this(DirectSequence.forceCreate(1, new A002024()), DirectSequence.forceCreate(1, new A002260()));
  }

  private A236347(final DirectSequence a002024, final DirectSequence a002260) {
    super(1, n ->
      a002260.a(Z.TWO.multiply(n)).subtract(a002260.a(Z.valueOf(n))).abs().add(a002024.a(Z.TWO
        .multiply(n))).subtract(a002024.a(Z.valueOf(n))));
  }
}
