package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a179.A179016;

/**
 * A213730 After zero, gives the numbers where finite "side-trees" (or "tendrils") of beanstalk branch off from its infinite trunk (A179016).
 * @author Gregory Morse
 */
public class A213730 extends LambdaSequence {

  /** Construct the sequence. */
  public A213730() {
    this(DirectSequence.forceCreate(0, new A179016()), DirectSequence.forceCreate(0, new A213729()));
  }

  private A213730(final DirectSequence a179016, final DirectSequence a213729) {
    super(0, n ->
      a179016.a(Z.valueOf(n).add(1)).add(Z.valueOf(-1).pow(a213729.a(Z.valueOf(n).add(1)))));
  }
}
