package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a084.A084844;
import irvine.oeis.a084.A084845;

/**
 * A352798 a(n) = 1/(cf[0;n,n,n,...,n] - cf[0;n,n,...,n]) where the first continued fraction has n+1 terms and the second has n terms.
 * @author Gregory Morse
 */
public class A352798 extends LambdaSequence {

  /** Construct the sequence. */
  public A352798() {
    this(DirectSequence.forceCreate(1, new A084844()), DirectSequence.forceCreate(1, new A084845()));
  }

  private A352798(final DirectSequence a084844, final DirectSequence a084845) {
    super(1, n ->
      a084844.a(Z.valueOf(n)).multiply(a084845.a(Z.valueOf(n))).multiply(Z.valueOf(-1).pow(Z.valueOf(n)
        .add(1))));
  }
}
