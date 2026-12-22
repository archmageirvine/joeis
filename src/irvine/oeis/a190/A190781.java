package irvine.oeis.a190;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a032.A032908;
import irvine.oeis.a061.A061447;
import irvine.oeis.a106.A106729;

/**
 * A190781 Lucas Aurifeuillian primitive part B of Lucas(10*n - 5).
 * @author Gregory Morse
 */
public class A190781 extends LambdaSequence {

  /** Construct the sequence. */
  public A190781() {
    this(DirectSequence.forceCreate(0, new A032908()), DirectSequence.forceCreate(1, new A061447()), DirectSequence.forceCreate(0, new A106729()));
  }

  private A190781(final DirectSequence a032908, final DirectSequence a061447, final DirectSequence a106729) {
    super(1, n ->
      Functions.GCD.z(a061447.a(Z.valueOf(10).multiply(n).subtract(5)), a032908.a(Z.valueOf(n))
        .multiply(a106729.a(Z.valueOf(n).subtract(1))).add(1)));
  }
}
