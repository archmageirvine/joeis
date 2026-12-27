package irvine.oeis.a106;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A106753 Discriminants, negated, of definite binary quadratic forms.
 * @author Gregory Morse
 */
public class A106753 extends FilterSequence {

  /** Construct the sequence. */
  public A106753() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (n.negate().mod(Z.FOUR).isZero() || n.negate()
        .mod(Z.FOUR).isOne()) && (!n.isSquare()));
  }
}
