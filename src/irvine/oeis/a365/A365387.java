package irvine.oeis.a365;

import irvine.oeis.a163.A163511;
import irvine.oeis.a331.A331410;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A365387 a(n) = A331410(n) * A331410(A163511(n)).
 * @author Gregory Morse
 */
public class A365387 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A365387() {
    this(new A331410());
  }

  private A365387(final A331410 value) {
    super(1, new A163511().skip(1), (n, v) -> value.a(n).multiply(value.a(v)));
  }
}
