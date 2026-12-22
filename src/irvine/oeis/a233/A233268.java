package irvine.oeis.a233;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a213.A213710;
import irvine.oeis.a218.A218600;

/**
 * A233268 The middle point of row n in binary beanstalk related sequences A179016, A218602, A218616, A233270, A233271.
 * @author Gregory Morse
 */
public class A233268 extends LambdaSequence {

  /** Construct the sequence. */
  public A233268() {
    this(DirectSequence.forceCreate(0, new A213710()), DirectSequence.forceCreate(0, new A218600()));
  }

  private A233268(final DirectSequence a213710, final DirectSequence a218600) {
    super(1, n ->
      new Q(a213710.a(Z.valueOf(n).subtract(1)).add(a218600.a(Z.valueOf(n))), 2).floor());
  }
}
