package irvine.oeis.a367;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a361.A361651;

/**
 * A367336 Number of permutations p of [n] such that p(i), p(i+3), p(i+6),... form an up-down sequence for i in {1,2,3}.
 * @author Gregory Morse
 */
public class A367336 extends LambdaSequence {

  /** Construct the sequence. */
  public A367336() {
    this(new A361651());
  }

  private A367336(final A361651 triangle) {
    super(0, n -> triangle.count(Math.toIntExact(n), 3));
  }
}
