package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000079;
import irvine.oeis.a055.A055396;
import irvine.oeis.a078.A078898;

/**
 * A249812 Permutation of natural numbers: a(n) = A000079(A055396(n+1)-1) * ((2*A078898(n+1))-1).
 * @author Gregory Morse
 */
public class A249812 extends LambdaSequence {

  /** Construct the sequence. */
  public A249812() {
    this(DirectSequence.create(new A000079()), DirectSequence.create(new A055396()), DirectSequence.forceCreate(0, new A078898()));
  }

  private A249812(final DirectSequence a000079, final DirectSequence a055396, final DirectSequence a078898) {
    super(1, n ->
      a000079.a(a055396.a(Z.valueOf(n).add(1)).subtract(1)).multiply(a078898.a(Z.valueOf(n).add(1))
        .multiply(2).subtract(1)));
  }
}
