package irvine.oeis.a368;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a071.A071571;
import irvine.oeis.a122.A122842;

/**
 * A368041 a(n) is the least number k such that k^2 can be written as the difference of two positive squares in exactly n ways.
 * @author Gregory Morse
 */
public class A368041 extends LambdaSequence {

  /** Construct the sequence. */
  public A368041() {
    this(DirectSequence.forceCreate(0, new A071571()), DirectSequence.create(new A122842()));
  }

  private A368041(final DirectSequence a071571, final DirectSequence a122842) {
    super(0, n -> a122842.a(Z.valueOf(n).add(1)).min(a071571.a(Z.valueOf(n)).multiply(2)));
  }
}
