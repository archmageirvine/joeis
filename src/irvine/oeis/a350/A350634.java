package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a339.A339399;

/**
 * A350634 Products of the parts s,t in each partition of k (= 2,3,...) into two parts, ordered by increasing k and then by increasing values of s*t (see example).
 * @author Gregory Morse
 */
public class A350634 extends LambdaSequence {

  /** Construct the sequence. */
  public A350634() {
    this(DirectSequence.create(new A339399()));
  }

  private A350634(final DirectSequence a339399) {
    super(1, n -> a339399.a(Z.TWO.multiply(n).subtract(1)).multiply(a339399.a(Z.TWO.multiply(n))));
  }
}
