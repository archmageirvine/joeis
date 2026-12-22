package irvine.oeis.a190;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a027.A027941;
import irvine.oeis.a061.A061447;
import irvine.oeis.a106.A106729;

/**
 * A190757 Lucas Aurifeuillian primitive part A of Lucas(10*n - 5).
 * @author Gregory Morse
 */
public class A190757 extends LambdaSequence {

  /** Construct the sequence. */
  public A190757() {
    this(DirectSequence.forceCreate(0, new A027941()), DirectSequence.forceCreate(1, new A061447()), DirectSequence.forceCreate(0, new A106729()));
  }

  private A190757(final DirectSequence a027941, final DirectSequence a061447, final DirectSequence a106729) {
    super(1, n ->
      Functions.GCD.z(a061447.a(Z.valueOf(10).multiply(n).subtract(5)), a027941.a(Z.valueOf(n)
        .subtract(1)).multiply(a106729.a(Z.valueOf(n).subtract(1))).add(1)));
  }
}
