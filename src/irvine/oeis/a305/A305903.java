package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a091.A091225;
import irvine.oeis.a091.A091226;

/**
 * A305903 Filter sequence for all such sequences b, for which b(A014580(k)) = constant for all k &gt;= 3.
 * @author Gregory Morse
 */
public class A305903 extends LambdaSequence {

  /** Construct the sequence. */
  public A305903() {
    this(DirectSequence.forceCreate(0, new A091225()), DirectSequence.forceCreate(0, new A091226()));
  }

  private A305903(final DirectSequence a091225, final DirectSequence a091226) {
    super(1, n ->
      (Z.valueOf(n)
        .compareTo(Z.SEVEN) < 0) ? Z.valueOf(n) : (!a091225.a(Z.valueOf(n)).isZero() ? Z.SEVEN : Z.THREE
        .add(n).subtract(a091226.a(Z.valueOf(n)))));
  }
}
