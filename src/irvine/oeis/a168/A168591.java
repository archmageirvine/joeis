package irvine.oeis.a168;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a027.A027907;

/**
 * A168591 a(n) = sum of the n-th power of the trinomial coefficients in row n of triangle A027907.
 * @author Gregory Morse
 */
public class A168591 extends LambdaSequence {

  /** Construct the sequence. */
  public A168591() {
    this(new A027907());
  }

  private A168591(final A027907 model) {
    super(0, n -> n == 0 ? Z.ONE : Integers.SINGLETON.sum(0, 2 * n, k -> model.a(n, k).pow(n)));
  }
}
