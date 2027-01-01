package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.SymmetricSumRepresentations;
import irvine.oeis.a003.A003586;
import irvine.oeis.a003.A003592;

/**
 * A308734 Number of ordered ways to write n as (2^a*3^b)^2 + (2^c*5^d)^2 + x^2 + y^2, where a,b,c,d,x,y are nonnegative integers with x &lt;= y.
 * @author Gregory Morse
 */
public class A308734 extends SymmetricSumRepresentations {

  private A308734(final DirectSequence smooth, final DirectSequence other) {
    super(1, 2, Z::square, k -> smooth.a(k).square(), k -> other.a(k).square());
  }

  /** Construct the sequence. */
  public A308734() {
    this(DirectSequence.create(0, new A003586()), DirectSequence.create(0, new A003592()));
  }
}
