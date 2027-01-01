package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.SymmetricSumRepresentations;
import irvine.oeis.a003.A003586;

/**
 * A308934 Number of ways to write n as (2^a*3^b)^2 + (2^c*3^d)^2 + x^2 + 2*y^2, where a,b,c,d,x,y are nonnegative integers with 2^a*3^b &gt;= 2^c*3^d.
 * @author Gregory Morse
 */
public class A308934 extends SymmetricSumRepresentations {

  private A308934(final DirectSequence smooth) {
    super(1, 2, k -> smooth.a(k).square(), Z::square, k -> k.square().multiply2());
  }

  /** Construct the sequence. */
  public A308934() {
    this(DirectSequence.create(0, new A003586()));
  }
}
