package irvine.oeis.a361;

import irvine.oeis.LambdaSequence;

/**
 * A361648 Number of permutations p of [n] such that p(i), p(i+2), p(i+4),... form an up-down sequence for i in {1,2}.
 * @author Gregory Morse
 */
public class A361648 extends LambdaSequence {

  /** Construct the sequence. */
  public A361648() {
    this(new A361651());
  }

  private A361648(final A361651 triangle) {
    super(0, n -> triangle.count(Math.toIntExact(n), 2));
  }
}
