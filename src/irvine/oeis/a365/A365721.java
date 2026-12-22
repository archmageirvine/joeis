package irvine.oeis.a365;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a356.A356867;

/**
 * A365721 The number of distinct prime factors in A356867(1+n), where A356867 is Sycamore's Doudna variant D(3).
 * @author Gregory Morse
 */
public class A365721 extends LambdaSequence {

  /** Construct the sequence. */
  public A365721() {
    this(DirectSequence.create(new A356867()));
  }

  private A365721(final DirectSequence a356867) {
    super(0, n -> Functions.OMEGA.z(a356867.a(Z.ONE.add(n))));
  }
}
