package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A333792 a(1) = 0, then after the first differences of A333793.
 * @author Gregory Morse
 */
public class A333792 extends LambdaSequence {

  /** Construct the sequence. */
  public A333792() {
    this(DirectSequence.forceCreate(1, new A333793()));
  }

  private A333792(final DirectSequence a333793) {
    super(1, n ->
      Z.ONE.equals(Z.valueOf(n)) ? Z.ZERO : a333793.a(Z.valueOf(n)).subtract(a333793.a(Z.valueOf(n)
        .subtract(1))));
  }
}
