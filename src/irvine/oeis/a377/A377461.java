package irvine.oeis.a377;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a001.A001405;
import irvine.oeis.a006.A006472;

/**
 * A377461 Number of ranked labeled trees compatible with the 2-leaf perfect phylogeny of sample size n that possesses the largest number of compatible ranked labeled trees.
 * @author Gregory Morse
 */
public class A377461 extends LambdaSequence {

  /** Construct the sequence. */
  public A377461() {
    this(DirectSequence.create(new A001405()), DirectSequence.forceCreate(1, new A006472()));
  }

  private A377461(final DirectSequence a001405, final DirectSequence a006472) {
    super(2, n ->
      a001405.a(Z.valueOf(n).subtract(2)).multiply(a006472.a(new Q(n, 2).floor()))
        .multiply(a006472.a(new Q(n, 2).ceiling())));
  }
}
