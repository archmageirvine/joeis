package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a001.A001615;

/**
 * A323364 Sum of Dedekind's psi, A001615, and its Dirichlet inverse, A323363.
 * @author Gregory Morse
 */
public class A323364 extends LambdaSequence {

  /** Construct the sequence. */
  public A323364() {
    this(DirectSequence.create(new A001615()), DirectSequence.forceCreate(1, new A323363()));
  }

  private A323364(final DirectSequence a001615, final DirectSequence a323363) {
    super(1, n -> a001615.a(Z.valueOf(n)).add(a323363.a(Z.valueOf(n))));
  }
}
